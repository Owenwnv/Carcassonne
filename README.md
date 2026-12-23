# Carcassonne

Implémentation du jeu de plateau Carcassonne, jouable en réseau et répartie en plusieurs programmes qui communiquent par WebSocket.

Projet universitaire réalisé en équipe de quatre pendant le semestre 6 de la Licence Informatique, à l'Université de Lille (janvier à avril 2026).

## Architecture

Chaque composant se connecte à un serveur central, le **reflector**, et échange avec les autres des messages texte (`ENTERS`, `ELECTS`, `OFFERS`, `PLACES`, `SCORES`, `BLAMES`, `CLOSES`).

| Dossier | Langage | Rôle |
|---|---|---|
| `java/` | Java 11, Maven | Plateau, tuiles et pioche, client réseau, superviseur qui distribue les tuiles |
| `haskell/` | Haskell | Moteur de règles et arbitre : validité des placements, détection des structures par parcours en largeur, scores |
| `jsreact/` | React 19 | Interface web : plateau, pose des tuiles et des meeples, scores |
| `python/` | Python | Enregistrement et relecture de parties |
| `journal/` | | Journal de bord de l'équipe |

## Lancer le projet

### Prérequis

- Java 11 ou plus et Maven
- Node.js et npm
- GHC, avec les paquets `websockets`, `text` et `containers`
- Python 3, avec le paquet `websockets`
- Un reflector à l'écoute sur `ws://localhost:3000`

Le reflector n'est pas inclus dans ce dépôt. Il est indispensable pour jouer une partie, mais pas pour compiler ni pour lancer les tests. Les cibles `make reflector` et `make all` supposent qu'il est présent à la racine.

### Jouer une partie

Une fois le reflector démarré, lancer chaque commande dans son propre terminal :

```bash
(cd jsreact && npm install)
make react     # interface sur http://localhost:3001
make referee   # arbitre Haskell
make java      # superviseur : la partie démarre après 10 secondes
```

Le superviseur attend les joueurs `bot2` et `react-viewer`. Le paramètre `player` de l'adresse de la page de jeu indique quel joueur on incarne, par exemple `?player=bot2`. Sans ce paramètre, on est spectateur.

### Tests

```bash
make test
```

## Équipe

- Zakaria Ait Lachguer
- Abderazak Kassa Beghdouche
- Wassim Meghari
- Owen Wanaverbecque

## Mentions

Projet pédagogique, sans but commercial et sans lien avec les éditeurs du jeu. Carcassonne est un jeu de Klaus-Jürgen Wrede.
