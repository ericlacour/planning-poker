package com.planningpoker.adapter.in.rest;

import java.net.URI;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

import com.planningpoker.application.SessionLimitReachedException;
import com.planningpoker.application.SessionNotFoundException;
import com.planningpoker.domain.InvalidDeckException;
import com.planningpoker.domain.InvalidPseudoException;
import com.planningpoker.domain.PseudoTakenException;
import com.planningpoker.domain.SessionFullException;

/**
 * Erreurs REST en {@code application/problem+json} (RFC 9457), conformes à {@code problem.json} :
 * {@code type} toujours présent, propriété {@code code} pour les erreurs métier. Un corps illisible (JSON invalide,
 * rôle ou règle de proposition inconnus, champ en trop) est traité par la classe mère : 400 sans {@code code}.
 */
@RestControllerAdvice
public class RestErrorHandler extends ResponseEntityExceptionHandler {

    static final String CODE = "code";
    private static final Logger LOG = LoggerFactory.getLogger(RestErrorHandler.class);
    static final URI ABOUT_BLANK = URI.create("about:blank");

    @ExceptionHandler(InvalidPseudoException.class)
    ProblemDetail invalidPseudo(HttpServletRequest request) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "Invalid pseudo.", request);
        problem.setProperty(CODE, "INVALID_PSEUDO");
        return problem;
    }

    @ExceptionHandler(InvalidDeckException.class)
    ProblemDetail invalidDeck(HttpServletRequest request) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "Invalid deck.", request);
        problem.setProperty(CODE, "INVALID_DECK");
        return problem;
    }

    @ExceptionHandler(SessionNotFoundException.class)
    ProblemDetail sessionNotFound(SessionNotFoundException e, HttpServletRequest request) {
        ProblemDetail problem = problem(HttpStatus.NOT_FOUND, e.getMessage(), request);
        problem.setProperty(CODE, "SESSION_NOT_FOUND");
        return problem;
    }

    @ExceptionHandler(PseudoTakenException.class)
    ProblemDetail pseudoTaken(PseudoTakenException e, HttpServletRequest request) {
        ProblemDetail problem = problem(HttpStatus.CONFLICT, e.getMessage(), request);
        problem.setProperty(CODE, "PSEUDO_TAKEN");
        return problem;
    }

    @ExceptionHandler(SessionFullException.class)
    ProblemDetail sessionFull(SessionFullException e, HttpServletRequest request) {
        ProblemDetail problem = problem(HttpStatus.CONFLICT, e.getMessage(), request);
        problem.setProperty(CODE, "SESSION_FULL");
        return problem;
    }

    @ExceptionHandler(SessionLimitReachedException.class)
    ProblemDetail sessionLimitReached(SessionLimitReachedException e, HttpServletRequest request) {
        ProblemDetail problem = problem(HttpStatus.SERVICE_UNAVAILABLE, e.getMessage(), request);
        problem.setProperty(CODE, "SESSION_LIMIT_REACHED");
        return problem;
    }

    /** {@code Retry-After} : secondes entières avant que la plus ancienne création sorte de la fenêtre. */
    @ExceptionHandler(TooManyCreationsException.class)
    ResponseEntity<ProblemDetail> tooManyCreations(TooManyCreationsException e,
            HttpServletRequest request) {
        // Une ligne par refus, sans IP ni autre détail identifiant.
        LOG.info("Session creation refused: too many creations from one client");
        ProblemDetail problem = problem(HttpStatus.TOO_MANY_REQUESTS, e.getMessage(), request);
        problem.setProperty(CODE, "TOO_MANY_REQUESTS");
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                .header(HttpHeaders.RETRY_AFTER, Long.toString(e.retryAfterSeconds()))
                .body(problem);
    }

    @ExceptionHandler(MalformedRequestException.class)
    ProblemDetail malformed(MalformedRequestException e, HttpServletRequest request) {
        return problem(HttpStatus.BAD_REQUEST, e.getMessage(), request);
    }

    /** Corps illisible : même détail que {@code problem/bad-request-malformed-body.json}. */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, MalformedRequestException.DETAIL);
        return handleExceptionInternal(ex, problem, headers, status, request);
    }

    /**
     * Spring 7 omet {@code type} quand il vaut {@code about:blank}, et depuis 7.1 ne renseigne plus {@code instance} ;
     * le contrat exige les deux.
     */
    @Override
    protected ResponseEntity<Object> createResponseEntity(@Nullable Object body, HttpHeaders headers,
            HttpStatusCode statusCode, WebRequest request) {
        if (body instanceof ProblemDetail problem) {
            if (problem.getType() == null) {
                problem.setType(ABOUT_BLANK);
            }
            if (problem.getInstance() == null && request instanceof ServletWebRequest servlet) {
                problem.setInstance(URI.create(servlet.getRequest().getRequestURI()));
            }
        }
        return super.createResponseEntity(body, headers, statusCode, request);
    }

    private static ProblemDetail problem(HttpStatus status, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setType(ABOUT_BLANK);
        return problem;
    }

    private static ProblemDetail problem(HttpStatus status, String detail, HttpServletRequest request) {
        ProblemDetail problem = problem(status, detail);
        problem.setInstance(URI.create(request.getRequestURI()));
        return problem;
    }
}
