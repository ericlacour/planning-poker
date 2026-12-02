---
title: "DESIGN : Planning Poker pour ateliers d'affinage"
status: final
created: 2026-09-29
updated: 2026-12-02
sources:
  - _bmad-output/planning-artifacts/prds/prd-planning-poker-2026-09-29/prd.md
  - _bmad-output/planning-artifacts/prds/prd-planning-poker-2026-09-29/addendum.md
  - _bmad-output/planning-artifacts/briefs/brief-planning-poker-2026-09-29/brief.md
  - charte-graphique-ovia.md
name: Planning Poker (nom provisoire)
description: Outil de planning poker d'équipe, sans publicité, pour les ateliers d'affinage. Il doit être chaleureux sans être austère, et concentré sans être froid. Web responsive, PC et téléphone, thème clair et thème sombre.
colors:
  # Thème clair (charte OVIA : Violine, Cavalier, Point, Sable, Blé, Page)
  background: '#F7F2EA'  # Page
  surface: '#FFFFFF'  # Blanc
  surface-muted: '#F3E9DC'  # Crème clair
  field: '#FBF8F4'  # Crème des champs
  foreground: '#000000'  # Texte principal
  muted-foreground: '#555555'  # Texte secondaire
  heading: '#511227'  # Violine : titres et nom de l'outil
  border: '#E2D3BF'  # Blé
  primary: '#82072A'  # Cavalier (rose Cavalier en sombre)
  primary-foreground: '#F3E9DC'  # Texte sur Cavalier
  primary-soft: '#F8E1E8'  # Rose pâle
  accent: '#FF2822'  # Point
  card-back: '#82072A'  # Cavalier
  card-back-pattern: '#C8B39F'  # Sable
  card-face: '#FFFFFF'
  card-ink: '#82072A'  # Cavalier
  card-frame: '#C8B39F'  # Sable
  success: '#1F7A45'
  success-soft: '#E4F4E7'
  warning: '#8A560C'
  warning-soft: '#FCF1DD'
  danger: '#D1121B'  # Point assombri pour le texte
  presence-online: '#1F7A45'
  presence-offline: '#8A7A7F'
  brand: '#511227'  # Violine
  brand-strong: '#82072A'  # Cavalier
  brand-foreground: '#FFFFFF'
  # Thème sombre (dérivé de la charte, qui n'en définit pas)
  background-dark: '#1A0A10'
  surface-dark: '#26111A'
  surface-muted-dark: '#331923'
  field-dark: '#1F0D15'
  foreground-dark: '#F7F2EA'
  muted-foreground-dark: '#C8B39F'
  heading-dark: '#F7F2EA'
  border-dark: '#4A2533'
  primary-dark: '#D08A9C'
  primary-foreground-dark: '#1A0A10'
  primary-soft-dark: '#3D1726'
  accent-dark: '#FF2822'
  card-back-dark: '#82072A'
  card-back-pattern-dark: '#C8B39F'
  card-face-dark: '#F7F2EA'
  card-ink-dark: '#82072A'
  card-frame-dark: '#C8B39F'
  success-dark: '#4CC27D'
  success-soft-dark: '#173A26'
  warning-dark: '#E3A94B'
  warning-soft-dark: '#3A2E17'
  danger-dark: '#FF5A52'
  presence-online-dark: '#4CC27D'
  presence-offline-dark: '#8A7A7F'
  brand-dark: '#511227'
  brand-strong-dark: '#82072A'
  brand-foreground-dark: '#F7F2EA'
typography:
  # Aptos (police Microsoft des postes Windows 11 / Microsoft 365), jamais téléchargée (NFR-10) ; secours Arial.
  display:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 22px
    fontWeight: '700'
    lineHeight: '1.25'
    letterSpacing: '0'
  title:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 18px
    fontWeight: '700'
    lineHeight: '1.3'
  body:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 16px
    fontWeight: '400'
    lineHeight: '1.5'
  label:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 14px
    fontWeight: '500'
    lineHeight: '1.4'
  card-value:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 26px
    fontWeight: '700'
    lineHeight: '1'
  card-corner:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 12px
    fontWeight: '700'
    lineHeight: '1'
  result-stat:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 20px
    fontWeight: '700'
    lineHeight: '1.2'
  result-value:
    fontFamily: 'Aptos, "Aptos Display", Arial, Helvetica, sans-serif'
    fontSize: 40px
    fontWeight: '700'
    lineHeight: '1'
rounded:
  sm: 10px
  md: 12px
  lg: 14px
  card: 10px
  full: 9999px
spacing:
  '1': 4px
  '2': 8px
  '3': 12px
  '4': 16px
  '5': 24px
  '6': 32px
  '7': 48px
  margin-mobile: 16px
  content-max: 960px
  panel-narrow: 400px
  panel-entry-pc: 640px
  seat-card-width-pc: 44px
  hand-card-width-pc: 60px
  session-min-height-pc: 650px
  touch-min: 44px
components:
  button-primary:
    background: '{colors.primary}'
    foreground: '{colors.primary-foreground}'
    radius: '{rounded.full}'
    minHeight: '{spacing.touch-min}'
  button-secondary:
    background: '{colors.surface}'
    foreground: '{colors.foreground}'
    border: '1px solid {colors.border}'
    radius: '{rounded.full}'
    minHeight: '{spacing.touch-min}'
  poker-card:
    background: '{colors.card-face}'
    foreground: '{colors.card-ink}'
    border: '1px solid {colors.border}'
    innerFrame: '1px solid {colors.card-frame}'
    radius: '{rounded.card}'
    typography: '{typography.card-value}'
    cornerTypography: '{typography.card-corner}'
    minWidth: '{spacing.touch-min}'
    aspectRatio: '2 / 3'
  poker-card-selected:
    background: '{colors.card-face}'
    foreground: '{colors.card-ink}'
    border: '3px solid {colors.primary}'
    borderDark: '3px solid {colors.card-ink-dark}'
    lift: '-12px'
  seat-card-back:
    background: '{colors.card-back}'
    pattern: '{colors.card-back-pattern}'
    radius: '{rounded.card}'
  seat-card-empty:
    background: 'transparent'
    border: '2px dashed {colors.muted-foreground}'
    radius: '{rounded.card}'
  seat-card-face:
    background: '{colors.card-face}'
    foreground: '{colors.card-ink}'
    border: '1px solid {colors.border}'
    radius: '{rounded.card}'
  result-panel:
    background: '{colors.surface}'
    radius: '{rounded.lg}'
    valueTypography: '{typography.result-value}'
    statTypography: '{typography.result-stat}'
  consensus-badge:
    background: '{colors.success-soft}'
    foreground: '{colors.success}'
    radius: '{rounded.full}'
  status-banner:
    background: '{colors.warning-soft}'
    foreground: '{colors.warning}'
    radius: '{rounded.md}'
  top-bar:
    background: '{colors.surface}'
    backdrop: 'blur(12px), surface à 85 %'
    borderBottom: 'filet signature de 3px : linear-gradient(90deg, {colors.brand} 0%, {colors.brand-strong} 70%, {colors.accent} 100%)'
    brandForeground: '{colors.heading}'
    brandAccent: '{colors.accent}'
    height: '68px'
  copy-link-button:
    background: '{colors.surface}'
    foreground: '{colors.foreground}'
    border: '1px solid {colors.border}'
    radius: '{rounded.full}'
    minHeight: '{spacing.touch-min}'
  participant-menu:
    background: '{colors.surface}'
    foreground: '{colors.foreground}'
    border: '1px solid {colors.border}'
    radius: '{rounded.md}'
  entry-form:
    background: '{colors.surface}'
    hero: '{colors.background}, bordure {colors.border}, filet signature de 3px en bas'
    heroForeground: '{colors.heading}'
    heroAccent: '{colors.accent}'
    radius: '{rounded.lg}'
    width: '{spacing.panel-narrow}'
    inputBackground: '{colors.field}'
    inputBorder: '1px solid {colors.border}'
    inputFocusHalo: '0 0 0 4px rgba(255, 40, 34, 0.16)'
    inputRadius: '{rounded.md}'
    segmentedSelected: '{colors.brand}'
    errorForeground: '{colors.danger}'
  action-bar:
    counterTypography: '{typography.label}'
    counterForeground: '{colors.muted-foreground}'
    gap: '{spacing.3}'
  state-screen:
    titleTypography: '{typography.display}'
    errorTitleForeground: '{colors.danger}'
    width: '{spacing.panel-narrow}'
  presence-dot:
    online: '{colors.presence-online}'
    offline: '{colors.presence-offline}'
    size: '10px'
---

## Charte de référence

Depuis le 02/12/2026, l'outil applique la **charte graphique du portail OVIA** (`charte-graphique-ovia.md`, dans ce
dossier), elle-même issue de la charte Groupement Mousquetaires et de la direction artistique OVIA :
- les couleurs maison **Violine** `#511227`, **Cavalier** `#82072A`, **Point** `#FF2822`, **Sable** `#C8B39F`,
  **Blé** `#E2D3BF` et **Page** `#F7F2EA` ; **jamais de bleu** ;
- la police **Aptos** (secours Arial) ;
- des tuiles arrondies (14 px), des pastilles et boutons en pilule, des ombres toujours teintées Violine ;
- le filet signature Violine → Cavalier → Point.

Ce document traduit la charte en jetons pour le planning poker. Quand ils s'en écartent, c'est pour l'accessibilité
ou pour une règle propre à l'outil ; chaque écart est signalé ci-dessous :
- **Danger** : le texte d'erreur utilise un Point assombri (`{colors.danger}`) : Point pur n'atteint pas 4,5:1 sur
  fond clair ;
- **Vert** : `{colors.success}` est plus foncé que le vert de la charte, pour le même contraste ;
- **Thème sombre** : la charte n'en définit pas ; celui de l'outil est dérivé de la palette (fond Violine très foncé,
  texte Page, Cavalier éclairci en rose Cavalier `#D08A9C` pour les actions) ;
- **Mouvement** : la charte fait se soulever cartes et boutons au survol ; l'outil garde un seul moment de mise en
  scène, la révélation (UX-DR10), et ne reprend donc pas ces mouvements.

## Brand & Style

L'outil appartient à l'équipe, et il doit le montrer : **chaleureux sans être austère, concentré sans être froid**. On s'en sert au milieu d'un atelier. Il doit donc s'effacer derrière la discussion, tout en rendant le moment du vote agréable.

L'expression visuelle suit ce principe, dans la charte OVIA :
- un fond Page (crème chaud) plutôt qu'un blanc clinique ;
- **Cavalier** pour ce qui est « à moi » ou « à faire maintenant » (bouton principal, carte choisie, focus), **Violine** pour les titres et les choix faits, et **Point** pour ce qui porte le message : le second mot du nom de l'outil et les erreurs ;
- des boutons en pilule, au texte gras ;
- de **vraies cartes à jouer** : face blanche avec la valeur rappelée dans deux coins opposés, et dos Cavalier à croisillons Sable, comme un jeu de cartes classique ;
- un seul moment de mise en scène : **la révélation**, où les cartes se retournent.

Le reste de l'interface est sobre, pour que l'équipe reste concentrée.

L'outil ne s'appuie sur aucune bibliothèque de composants imposée : le choix reviendra à l'architecture. Les jetons de ce document sont donc des valeurs concrètes. Si l'architecture retient un système de composants, ces jetons en surchargeront les valeurs par défaut.

## Colors

La palette est celle de la charte OVIA, et chaque couleur a un rôle. Chaque jeton existe en version claire et en version sombre (suffixe `-dark`).

- **Fonds** (`{colors.background}`, `{colors.surface}`, `{colors.surface-muted}`, `{colors.field}`) : Page pour la page, du blanc pour les panneaux et les cartes, un crème clair pour les zones secondaires comme la main de cartes, et un crème très pâle pour les champs de saisie. Le fond de page est uni. En thème sombre, on passe à un Violine presque noir, jamais à un noir pur.
- **Textes** (`{colors.foreground}`, `{colors.muted-foreground}`, `{colors.heading}`) : noir pour le texte courant, gris `#555555` pour le texte secondaire, Violine pour les titres et le nom de l'outil.
- **Bordures** (`{colors.border}`) : Blé, la couleur la plus présente de la charte : panneaux, champs, boutons secondaires, pastilles.
- **Cavalier** (`{colors.primary}`, texte `{colors.primary-foreground}`, fond pâle `{colors.primary-soft}`) : il marque le bouton d'action principal, le contour de **la carte que j'ai choisie**, l'anneau de focus et les éléments actifs. Le dos des cartes (`{colors.card-back}`) et les valeurs imprimées sur les cartes (`{colors.card-ink}`) sont aussi en Cavalier. Il n'est jamais utilisé en décoration.
- **Violine** (`{colors.brand}`, `{colors.brand-strong}`, texte `{colors.brand-foreground}`) : le fond de l'option choisie des boutons segmentés, et le début du filet signature.
- **Point** (`{colors.accent}`) : ce qui porte le message. Le second mot du nom de l'outil, « Poker », est en Point, **dans la barre du haut comme dans le bandeau du formulaire d'entrée** ; le premier mot, « Planning », est en `{colors.heading}` aux deux endroits (Violine en clair, Page en sombre), comme le logo OVIA. Point termine aussi le filet signature et colore le halo des champs actifs.
- **Sable** (`{colors.card-back-pattern}`, `{colors.card-frame}`) : les croisillons du dos des cartes et le liseré intérieur des faces. Comme les cartes restent claires en thème sombre, ces couleurs ne changent pas.
- **Vert** (`{colors.success}`) : il est réservé au **consensus** et à la présence « connecté ». Il ne sert à rien d'autre.
- **Ambre** (`{colors.warning}`) : il est réservé au bandeau « Reconnexion… », sur le fond `{colors.warning-soft}`. Il n'indique jamais une erreur définitive. L'écran « Réveil du serveur… » n'utilise pas l'ambre : son titre est en Violine, et l'animation montre des dos de carte.
- **Rouge d'erreur** (`{colors.danger}`, un Point assombri ; Point éclairci en thème sombre) : il est **toujours accompagné d'une icône et d'un texte**. Il signale les erreurs définitives, comme un pseudo refusé, une session introuvable ou un serveur indisponible.
- **Gris de présence** (`{colors.presence-offline}`, gris teinté de la charte, sans bleu) : il indique un participant déconnecté.

**Dégradé signature** : `linear-gradient(90deg, {colors.brand} 0%, {colors.brand-strong} 70%, {colors.accent} 100%)`, en filet de 3 px sous la barre du haut et sous le bandeau du formulaire d'entrée.

**À éviter :** le bleu, sous toutes ses formes ; les dégradés ailleurs que sur le filet signature ; un accent décoratif hors palette ; les grandes surfaces pleines de Point.

Tous les couples texte/fond respectent le contraste WCAG AA : 4,5:1 pour le texte courant, 3:1 pour les grands textes et les éléments graphiques (vérifié par `frontend/scripts/contrast.test.mjs`, dans les deux thèmes). Point n'atteint que 3,3:1 sur Page : il n'est donc employé en texte que pour le nom de l'outil, en gras d'au moins 19 px (grand texte).

## Typography

La police est **Aptos**, celle de la charte OVIA, installée sur les postes Windows 11 et Microsoft 365. Elle n'est jamais téléchargée (NFR-10) : sans elle, le navigateur prend `Aptos Display`, puis **Arial**, Helvetica et la police sans empattement du système. Les titres sont en gras (700), le texte en regular (400), les libellés en 500. L'interlettrage reste à 0.

- `{typography.display}` : titres des écrans d'accueil et d'erreur, en Violine (`{colors.heading}`), 22 px gras comme les titres de page du portail.
- `{typography.title}` : titres de panneaux, par exemple « Participants » ou « Résultat ».
- `{typography.body}` : texte courant, champs de saisie.
- `{typography.label}` : pseudos, compteurs, boutons.
- `{typography.card-value}` : valeur imprimée sur une carte (0, 1, 2, 3, 5, 8, 13, 21, ?, ☕).
- `{typography.card-corner}` : valeur rappelée dans les coins d'une carte.
- `{typography.result-value}` : la moyenne, affichée en grand dans le résultat.
- `{typography.result-stat}` : la valeur la plus votée, le minimum et le maximum, sous la moyenne.

Les chiffres utilisent des chasses fixes (`font-variant-numeric: tabular-nums`) pour que les valeurs restent alignées. La moyenne est au format français : « 5,3 ».

## Layout & Spacing

On utilise une échelle en multiples de 4 : `{spacing.1}` à `{spacing.7}`. Le contenu est centré, avec une largeur maximale de `{spacing.content-max}`. Sur téléphone, les marges latérales valent `{spacing.margin-mobile}`.

L'écran de session s'organise en trois bandes verticales :
1. **la barre du haut** (68 px, hauteur de bandeau de la charte) : nom de l'outil, bouton « Copier le lien », et le menu du participant, qui contient le choix du thème (et plus le choix du rôle) ;
2. **la table** : les participants, chacun représenté par une place avec sa carte posée devant lui. Juste en dessous se trouvent la barre d'action (compteur de votes et boutons) et, une fois les votes révélés, le panneau de résultat ;
3. **la main** : les 10 cartes, fixées en bas de l'écran. Sur PC, elles tiennent sur une ligne. Sur téléphone, elles sont disposées en 2 lignes de 5 cartes, dans un tiroir fixe en bas.

**Sur PC, l'écran Session tient sans défilement.** Avec 13 participants (NFR-4), tour révélé compris, tout doit être visible dans une zone utile de 1280 × `{spacing.session-min-height-pc}`, soit un écran de 1366 × 768 une fois retirée l'interface du navigateur. Ce budget vertical s'obtient ainsi :
- **barre du haut** : 68 px ;
- **table** : au plus 2 rangées de 7 places. Les cartes de la table font `{spacing.seat-card-width-pc}` de large, en proportion 2:3, soit 66 px de haut, et chaque rangée mesure environ 110 px avec le pseudo et la mention ;
- **barre de décision** : environ 72 px. Sur PC, le résultat n'occupe pas un panneau séparé : il prend place **dans la barre d'action**, à gauche des boutons, à la place du compteur (voir Panneau de résultat) ;
- **main** : les cartes font `{spacing.hand-card-width-pc}` de large, soit 90 px de haut, et la main mesure environ 130 px avec le soulèvement de 12 px.

Le total, avec les espacements, reste sous 600 px. Si la fenêtre est moins haute que le budget, seule la table défile, dans sa propre zone. La barre du haut, la barre de décision et la main restent toujours visibles.

Ce document fixe la géométrie. Le comportement du tiroir et de la barre d'action sur téléphone (repli en tour révélé, placement du panneau de résultat) est décrit dans `EXPERIENCE.md`, section Responsive & Platform.

Tout élément sur lequel on peut appuyer mesure au moins `{spacing.touch-min}`, soit 44 × 44 px (NFR-5).

Les écrans **Accueil**, **Rejoindre** et les écrans d'état tiennent en une seule colonne. Sur PC, c'est un panneau centré de `{spacing.panel-narrow}` de large ; le formulaire d'entrée s'élargit à `{spacing.panel-entry-pc}` à partir de 700 px de large, pour que les cartes de la session tiennent sur une ligne. Ces écrans tiennent sans défiler dans un navigateur de 1280 × 600 px (écran 1920 × 1080 affiché à 150 %, réglage recommandé par Windows) : quand la fenêtre fait moins de 800 px de haut, le formulaire resserre ses espacements et masque son dos de carte, déjà présent dans la barre du haut. Le nom de l'outil sert de titre, en `{typography.display}`.

## Elevation & Depth

Le relief reste discret, et toutes les ombres sont **teintées Violine** (`rgb(81 18 39 / …)`), jamais grises ni noires :
- les panneaux posés sur le fond ont une ombre très légère ;
- la carte que j'ai choisie **se soulève** de 12 px avec une ombre plus marquée. C'est le seul endroit où l'ombre porte un sens ;
- sur téléphone, le tiroir de la main a une ombre vers le haut, qui le détache de la table.

En thème sombre, on remplace les ombres par des surfaces un peu plus claires (`{colors.surface-muted-dark}`).

## Shapes

Les coins suivent les tuiles arrondies de la charte OVIA :
- `{rounded.sm}` pour les petits éléments (QR code) ;
- `{rounded.md}` pour les champs de saisie, les menus et les bandeaux, dont celui du formulaire d'entrée ;
- `{rounded.full}` (pilule) pour les boutons, les boutons segmentés et les pastilles de cartes du formulaire ;
- `{rounded.card}` pour les cartes ;
- `{rounded.lg}` (14 px, rayon de base de la charte) pour les panneaux.

Le bouton principal porte une ombre douce Violine et passe en Violine au survol (aucune ombre en thème sombre). Les cartes gardent leur proportion 2:3, parce qu'elles doivent ressembler à des cartes.

## Components

Les composants sont regroupés par zone : d'abord les cartes, puis les barres et panneaux de l'écran de session, de haut en bas, et enfin les écrans à une colonne.

### Cartes

- **Carte de la main** (`poker-card`) : c'est **une vraie carte à jouer**. Face `{colors.card-face}`, liseré intérieur fin `{colors.card-frame}`, grande valeur centrée en `{typography.card-value}` et en `{colors.card-ink}`. La même valeur est rappelée en petit (`{typography.card-corner}`) dans le coin supérieur gauche et, retournée à 180°, dans le coin inférieur droit. Au survol ou au focus, la bordure passe en `{colors.primary}`. Les cartes `?` et `☕` ont exactement la même anatomie.
  - **Une fois choisie** (`poker-card-selected`), la carte garde sa face blanche, s'entoure d'un contour épais et se soulève de 12 px. Ce contour est en `{colors.primary}` en thème clair et en `{colors.card-ink-dark}` en thème sombre, ce qui garantit un contraste d'au moins 3:1 sur la face claire.
  - **Grisée** (tour révélé, ou observateur) : opacité réduite et désaturée ; la carte garde le focus mais ne réagit plus. Un observateur voit toujours la main, grisée.
- **Bascule de rôle** (`hand-role`) : en bas à gauche de la main, les deux boutons segmentés « Je vote » / « J'observe » du formulaire d'entrée (fond `{colors.surface}`, bordure `{colors.border}`) ; le rôle actuel a un fond `{colors.brand}` et un texte `{colors.brand-foreground}`, avec un contour `{colors.primary}` en thème sombre. Sous 900 px, elle passe sous les cartes, alignée à gauche.
- **Dos de carte** (`seat-card-back`, réutilisé tel quel pour le logo de la barre du haut et pour l'animation de réveil) : une marge blanche entoure un motif à croisillons en losanges (`{colors.card-back-pattern}` sur `{colors.card-back}`). Ce motif n'est pas un dégradé : il est donc autorisé.
- **Mentions de place** (« (toi) », « observe », « n'a pas voté », « déconnecté », « visible par toi seul », « votera au prochain tour ») : `{typography.label}` en `{colors.muted-foreground}`.
- **Place d'un participant** : pseudo en `{typography.label}` et pastille de présence (`presence-dot`). Devant chaque place, une carte peut prendre trois aspects :
  - **vide** (`seat-card-empty`) : bordure en pointillés. Le participant n'a pas encore voté ;
  - **dos** (`seat-card-back`) : le dos de carte décrit ci-dessus. Le participant a voté ;
  - **face** (`seat-card-face`) : même anatomie que la carte de la main (valeur centrale et coins), en plus petit. La valeur est visible après la révélation. Pendant un tour caché, ma propre place montre la face de ma carte, avec la mention « visible par toi seul » sous la carte, en `{typography.label}` et `{colors.muted-foreground}`.

  Un observateur n'a pas de carte : la mention « observe » occupe l'emplacement de la carte. Un participant déconnecté garde son opacité normale : son pseudo passe en `{colors.muted-foreground}`, sa pastille devient grise et le libellé « déconnecté » s'affiche. Sa carte garde son aspect.

### Écran de session

- **Barre du haut** (`top-bar`) : fond `{colors.surface}` à 85 % et flouté, filet signature de 3 px en bas, 68 px de haut. À gauche, le nom de l'outil (« Planning » en `{colors.heading}`, « Poker » en `{colors.accent}`, 20 px gras) est précédé d'un petit dos de carte qui sert de logo. À droite se trouvent le bouton « Copier le lien » (`copy-link-button`, un bouton secondaire avec une icône de lien), puis le menu du participant (`participant-menu`). Ce menu affiche le pseudo et une flèche, et s'ouvre en liste déroulante sous la barre, avec les seuls choix de thème « Automatique », « Clair » et « Sombre ».
- **Bandeau d'état** (`status-banner`) : bandeau ambre sous la barre du haut, pour « Reconnexion… » uniquement. Les erreurs définitives n'utilisent jamais ce bandeau : elles s'affichent en écran d'état ou sous le champ concerné.
- **Barre d'action** (`action-bar`) : à gauche, le compteur « N votes sur M » en `{typography.label}` et `{colors.muted-foreground}`. À droite, le bouton secondaire puis le bouton principal, espacés de `{spacing.3}`. Un bouton inactif passe à 40 % d'opacité.
  - **Bouton principal** (`button-primary`) : il n'y en a qu'un à la fois dans la barre d'action. C'est « Révéler les votes » quand le tour est caché, et « Nouveau tour » quand il est révélé. Les autres actions sont des boutons secondaires (`button-secondary`).
- **Panneau de résultat** (`result-panel`) : la moyenne en `{typography.result-value}`, avec le libellé « Moyenne ». Le badge « Consensus ! » (`consensus-badge`) s'affiche en vert à côté quand il y a consensus. En dessous, trois valeurs côte à côte en `{typography.result-stat}`, chacune avec son libellé : « Plus votée » (suivie du nombre de votes, par exemple « 5 · 4 votes »), « Min » et « Max ».
- **Panneau de résultat sur PC** : il est intégré à la barre d'action, sur une seule rangée d'environ 72 px. À gauche se trouvent la moyenne en `{typography.result-stat}` agrandie à 28 px avec son libellé « Moyenne », le badge « Consensus ! », puis « Plus votée », « Min » et « Max » en `{typography.result-stat}`. À droite se trouvent les boutons. Le compteur « N votes sur M » disparaît quand le tour est révélé : il n'a plus d'utilité.
  - **Sur téléphone**, le panneau tient sur une ligne condensée, « Moy. 6,3 · Plus votée 5 (4) · Min 3 · Max 13 », en `{typography.label}`, avec la moyenne en `{typography.result-stat}`. Le badge « Consensus ! » reste à côté. Si la ligne déborde, par exemple en cas d'égalités, elle passe sur deux lignes : la moyenne et le badge sur la première, le reste sur la seconde.

### Écrans à une colonne

- **Formulaire d'entrée** (`entry-form`) : panneau `{colors.surface}` de `{spacing.panel-narrow}` de large (`{spacing.panel-entry-pc}` sur PC), `{rounded.lg}`. En tête, un bandeau `{colors.background}` bordé de `{colors.border}` et souligné du filet signature porte le dos de carte et le nom de l'outil, **dans les mêmes couleurs que la barre du haut** : « Planning » en `{colors.heading}`, « Poker » en `{colors.accent}`. Le champ a un fond `{colors.field}` et une bordure `{colors.border}`. Sa bordure passe en `{colors.primary}` au focus, avec un halo Point à 16 %, et en `{colors.danger}` en cas d'erreur ; le message d'erreur s'affiche alors dessous, avec une icône « ! ». Le rôle se choisit avec deux boutons segmentés côte à côte, « Je vote » et « J'observe » : l'option choisie a un fond `{colors.brand}` et un texte `{colors.brand-foreground}`. En dessous, le bouton principal occupe toute la largeur.
- **Écran d'état** (`state-screen`) : colonne centrée de `{spacing.panel-narrow}`. En haut, trois dos de carte animés pour le réveil, ou une icône pour une erreur. Viennent ensuite le titre en `{typography.display}` (en `{colors.heading}` pour le réveil, en `{colors.danger}` pour une erreur), un texte en `{typography.body}` et enfin le bouton principal.

Maquettes de référence (en cas de conflit, ce document fait foi ; sommaire navigable : `mockups/index.html`) :
- `mockups/session-pc.html` : cartes, places et barre d'action ;
- `mockups/session-telephone.html` : thème sombre et tiroir ;
- `mockups/rejoindre.html` : formulaire d'entrée, dont le choix des cartes de la session ;
- `mockups/etats.html` : écrans d'état.

## Do's and Don'ts

| À faire | À ne pas faire |
|---|---|
| Réserver Cavalier à « ma carte », aux cartes et à l'action principale, et Point au nom de l'outil et aux erreurs | Utiliser Point pour décorer, ou en grands aplats |
| Rester dans la palette OVIA (Violine, Cavalier, Point, Sable, Blé, Page) | Introduire du bleu, même pour un lien ou un focus |
| Écrire le nom de l'outil partout de la même façon : « Planning » Violine, « Poker » Point | Changer ses couleurs selon le fond où il est posé |
| Dessiner de vraies cartes à jouer : coins, valeur centrale, dos à croisillons | Faire des cartes qui ne sont que des boutons carrés |
| Réserver le vert au consensus et à la présence | Mettre du vert sur un simple succès (« Lien copié ») : un texte suffit |
| Avoir un seul bouton principal visible à la fois | Mettre « Révéler » et « Effacer » côte à côte avec le même poids |
| Animer le retournement des cartes à la révélation, et seulement là | Animer partout, ou ajouter des confettis |
| Utiliser Aptos, avec Arial en secours | Télécharger des polices web |
| Faire des cartes d'au moins 44 px de côté | Réduire les cartes sur téléphone pour tout faire tenir sur une ligne |
| Utiliser un Violine presque noir pour le fond du thème sombre | Utiliser un noir pur `#000` comme fond sombre |
| Teinter les ombres en Violine | Des ombres grises ou noires |
