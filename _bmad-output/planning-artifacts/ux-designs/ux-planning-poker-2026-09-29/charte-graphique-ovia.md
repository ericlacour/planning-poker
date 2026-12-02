# Charte graphique du portail OVIA — Pilotage agile

*Relevé du 2026-12-02 à partir du code du front (`daily-agile-view`), principalement `src/styles.css`.*

Le portail suit deux références :
- **Charte Groupement Mousquetaires** (2026-10-13) : bordeaux, rouge vif, beige, taupe ; **jamais de bleu** ;
- **Direction artistique OVIA** (2026-11-09) : signature « One vision. All in. », police Aptos, tuiles arrondies,
  noms de couleurs maison (Violine, Cavalier, Point, Sable, Blé, Page).

---

## 1. Couleurs

### Palette principale OVIA

| Nom OVIA | Hex | Rôle dans le portail | Jeton CSS |
|---|---|---|---|
| **Violine** | `#511227` | Menu latéral, titres de page, onglet actif, bandeaux des fiches, grande carte « Outils IA » | `--sidebar`, `--chart-4` |
| **Cavalier** | `#82072A` | Couleur principale : boutons, liens, rubriques, focus, icônes | `--primary`, `--ring`, `--chart-2` |
| **Point** | `#FF2822` | Ce qui porte le message : point du logo, alertes, erreurs, état « en cours » | `--destructive`, `--danger`, `--chart-1` |
| **Sable** | `#C8B39F` | Petites pointes du logo, icône de l'onglet actif, bordure au survol, focus sur fond Violine | `--chart-3`, `--sidebar-ring` |
| **Blé** | `#E2D3BF` | Bordures, champs, fonds secondaires et atténués (couleur la plus utilisée) | `--border`, `--input`, `--secondary`, `--muted` |
| **Page** | `#F7F2EA` | Fond général des pages ; grandes pointes du logo sur fond foncé | `--background` |
| Blanc | `#FFFFFF` | Cartes, fenêtres, bandeau de page (blanc à 85 % flouté) | `--card`, `--popover` |

### Textes

| Usage | Hex | Jeton |
|---|---|---|
| Texte principal | `#000000` | `--foreground` |
| Texte secondaire | `#555555` | `--muted-foreground` |
| Texte courant teinté (paragraphes d'aide) | `#4A3A3F` | — |
| Texte discret (sous-titres, méta) | `#6B5A5F` | — |
| Titres de section estompés (FAQ) | `#8A7A7F` | — |
| Texte sur fond Cavalier | `#F3E9DC` | — |

### Fonds teintés et nuances

| Usage | Hex |
|---|---|
| Rose pâle (pastilles d'icône, accent, survol des puces) | `#F8E1E8` / `#F7E6EA` (`--primary-soft`, `--accent`) |
| Crème des champs de saisie | `#FBF8F4` |
| Crème clair (anneaux de focus des puces) | `#F3E9DC` |
| Rouge pâle (fond d'alerte) | `#FFE9E8` (`--danger-soft`) |
| Bordure du menu | `#6E2A40` (`--sidebar-border`) |

### Couleurs d'état

Le vert et l'orange sont conservés uniquement pour les états (avancement, vigilance).

| État | Couleur | Fond pâle |
|---|---|---|
| Succès / avancement | `oklch(0.72 0.18 145.7)` (vert) — `#2E9E5B` pour les pastilles « enregistré » | `oklch(0.96 0.04 146.2)` |
| Vigilance | `oklch(0.72 0.16 65.7)` (orange) | `oklch(0.97 0.04 77.3)` |
| Danger / erreur | `#FF2822` | `#FFE9E8` |

Risques ROAM (page Risques) : fonds pâles teintés, titre dans la couleur de l'état, texte Violine
(ex. Accepté `#D7A85A`, Atténué `#E0526A`).

### Graphiques

| Ordre | Couleur |
|---|---|
| Série 1 | Point `#FF2822` |
| Série 2 | Cavalier `#82072A` |
| Série 3 | Sable `#C8B39F` |
| Série 4 | Violine `#511227` |
| Série 5 | Gris `#555555` |

Burn-up de PI : Réalisé en Violine (trait épais), Tickets seuls en Sable foncé `#A89079`,
Trajectoire idéale en rose Cavalier `#D08A9C` en tirets ; projections en pointillés.

### Dégradés signature

- **Filet du bandeau de page** (3 px) : `linear-gradient(90deg, #511227 0%, #82072A 70%, #FF2822 100%)`
- **Fond du menu latéral** : halo Cavalier en haut à gauche, halo Point très léger en bas à droite, sur
  `linear-gradient(180deg, #5C1631 0%, #511227 45%, #3D0C1E 100%)`
- **Texte brillant** (accueil) : `linear-gradient(100deg, #FFFFFF 20%, #E2D3BF 40%, #FFFFFF 60%)` animé

### Ombres (toujours teintées Violine)

- Carte au survol : `0 16px 32px rgba(81, 18, 39, 0.16)`
- Barre d'onglets : `0 4px 14px rgba(81, 18, 39, 0.07)`
- Onglet actif : `0 6px 16px rgba(81, 18, 39, 0.28)`

---

## 2. Typographie

| Élément | Valeur |
|---|---|
| Police | **Aptos** (police Microsoft des postes Windows 11 / Microsoft 365, non hébergée), secours `Aptos Display`, **Arial**, Helvetica, sans-serif |
| Graisses | Titres en **gras (700)**, texte en regular (400), quelques libellés en semi-gras (600) |
| Interlettrage | 0 par défaut ; petites capitales des rubriques à `0.12em` |
| Titre de page (h1) | 22 px, gras, Violine |
| Rubrique au-dessus du titre | 11 px, gras, MAJUSCULES, interlettrage 0.12em, Cavalier, précédée d'un point rouge (Point) |
| Texte courant | 14 px (`text-sm`) — taille la plus utilisée |
| Texte secondaire / libellés | 12 px (`text-xs`), 11 px pour les méta |
| Chiffres clés | 24 à 36 px, gras |
| Logo « OVIA » | gras, « OV » Violine (fond clair) ou blanc (fond foncé), « IA » en Point |

Aucune police web n'est chargée.

---

## 3. Formes et espacements

| Élément | Valeur |
|---|---|
| Rayon de base (`--radius`) | **14 px** — cartes et tuiles (`rounded-lg`) |
| Déclinaisons | sm 10 px · md 12 px · lg 14 px · xl 18 px · 2xl 22 px · 3xl 26 px · 4xl 30 px |
| Pastilles, onglets, boutons de choix, sélecteurs | entièrement arrondis (`rounded-full`) |
| Champs de saisie | arrondis, bordure Blé, fond crème `#FBF8F4` |
| Bordures | 1 px Blé `#E2D3BF` (1,5 px pour les puces de filtre) |
| Bandeau de page | collant en haut, hauteur min. 68 px, fond blanc 85 % flouté, filet dégradé de 3 px |
| Menu latéral | 16 rem ouvert, 5 rem rétracté (icônes seules) sur grand écran ; tiroir sur mobile |
| Focus clavier | anneau Cavalier ; sur fond Violine : Sable ; halo `0 0 0 4px rgba(255, 40, 34, 0.16)` sur les champs |

---

## 4. Logo et iconographie

- **Symbole OVIA** : un point rouge (Point) au centre, vue à 360° autour : quatre grandes pointes
  (Violine sur fond clair, Page sur fond foncé) et quatre petites pointes en diagonale (Sable) qui convergent vers le point.
- **Favicon** : symbole sur fond Violine (`/favicon.svg`, `.ico` et `.png` en secours).
- **Icônes** : bibliothèque **Lucide** (`lucide-react`), en Cavalier sur fond clair, dans des pastilles rose pâle `#F8E1E8`.
- **Robot OVIA** : mascotte de l'Agent IA (Violine, Blé, Sable, Cavalier, antenne Point), 64 px, ombre douce Violine ;
  bulle « Une question ? Demandez à l'agent OVIA » en Violine, texte Blé.

---

## 5. Mouvement

- Cartes qui se soulèvent au survol (−4 à −5 px), boutons (−2 px), entrées du menu qui glissent (2 px).
- Logo en filigrane qui tourne très lentement, point du logo qui pulse, apparition des blocs par glissement vers le haut.
- Durées courtes : 0,18 à 0,25 s (`ease`).
- **Toutes les animations sont coupées** si l'utilisateur a demandé de réduire les mouvements (`prefers-reduced-motion`).

---

## 6. Socle technique

- Tailwind CSS 4 (jetons déclarés dans `@theme inline`), composants **shadcn/ui** style « new-york » (Radix UI).
- Graphiques : **Recharts** ; notifications : **Sonner**.
- Thème sombre : présent dans le CSS (valeurs shadcn d'origine, bleutées) mais **non adapté à la charte** ni utilisé.
- Export PDF : A4 paysage, sans menu ni boutons, couleurs conservées.
