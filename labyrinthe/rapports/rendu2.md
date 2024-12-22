# Rapport de Rendu 2

## Fonctionnalités

1. **Génération des tuiles avec orientation aléatoire** (niveau 2).
2. **Plateau généré avec certaines tuiles fixes et d'autres aléatoires** (niveau 3).
3. **Placement des objectifs de manière aléatoire**, mais pas sur les cases de départ des joueurs (niveau 3).
4. **Distribution aléatoire des objectifs**.
5. **Le déplacement des pions** n'est pas possible dans notre jeu... sauf quand ils sont sur une ligne qui se fait bouger
6. **Les lignes/colonnes de tuiles peuvent se déplacer** comme dans le jeu, une ligne sur deux. Il est interdit de déplacer une ligne dans le sens inverse du tour précédent, et un joueur sur la case de sortie est éjecté à l'opposé (niveau 4).
7. **Les objectifs fonctionnent théoriquement**, mais étant donné que les joueurs ne peuvent pas se déplacer, ils ne peuvent pas récupérer les objectifs.
8. Un **bouton de fin de tour** permet de passer au tour suivant.
9. Lorsque **tous les objectifs sont récupérés par un joueur et qu'il revient à son spawn**, une frame de fin de partie est affichée, indiquant le vainqueur.

- **Bonus 1** : Une tuile supplémentaire peut être tournée de 90° par un clic sur un bouton.

---

## Évolution des Choix de Conception

### Vue

- Nous avons amélioré la séparation des différentes parties du jeu en ajoutant :
    - Une **classe Board** pour le plateau de jeu,
    - Une **classe Players** pour la gestion des joueurs,
    - Une **classe Control**, qui gère les contrôles (fin du tour et actions des joueurs),
    - Une **classe EndGame**, pour afficher la fin du jeu.

  Cette séparation permet une gestion plus claire des responsabilités et une meilleure modularité de l'affichage.

### Modèle

- **Ajout d'observateurs** :
    - Un **BoardObserver**, qui s'occupe des mouvements des lignes de tuiles,
    - Un **GameObserver**, qui gère les tours des joueurs,
    - Un **TileObserver**, qui observe la rotation des tuiles,
    - Un **PlayerObserver**, qui surveille les mouvements des joueurs et la gestion de leurs objectifs.

- **Gestion des coordonnées des tuiles** :
    - Les coordonnées ne sont désormais plus stockées dans la classe **Tile**, mais sont gérées uniquement via leur position dans le tableau du **BoardGame**.
    - Ce changement permet d'éviter la duplication de variables pour une même donnée, réduisant ainsi les risques d'erreurs.

- **Suppression de l'attribut d'orientation dans Tile** :
    - Nous avons pour les mêmes raisons retiré l'attribut **orientation** dans la classe **Tile** et introduit à la place une méthode **getOrientation()**, qui détermine la direction de la tuile en fonction de son tableau d'inputs. Nous avons gardé les coordonées dans le plateau plutot que dans les tuiles car les méthodes du plateau en avait plus besoin donc ca réduisait le nombre d'opérations.

- **Ajout d'un identifiant unique pour chaque joueur** :
    - Chaque **Player** possède désormais un **identifiant (id)** permettant de les différencier facilement.

### Contrôleur

- Nous avons choisi de conserver un **GameController** unique, qui possède le **Game** en tant qu'attribut.
    - Ce choix a été motivé par la simplicité du modèle, où il n'y a pas un grand nombre de méthodes de contrôle. Le contrôleur peut facilement accéder à toutes les méthodes nécessaires via l'attribut **game**.

---

## Autres Choix de Conception

- **Retour à la case départ** : Nous avons représenté le retour à la case départ comme un objectif distinct, car il partage les mêmes caractéristiques que les autres objectifs et simplifie la gestion de la fin du jeu.

- **Classe Game** : Elle supervise les interactions entre les classes du modèle et entre le modèle et le contrôleur.

- **Player Factory** : Cette classe distribue les objectifs aux joueurs. Elle gère notamment l'attribution de l'objectif de retour au départ et évite, grâce à un attribut statique, de donner des doublons.

- **Représentation des joueurs** : Les joueurs sont représentés par des **triangles** positionnés au centre de la tuile, mais décentrés, afin de faciliter le chevauchement des images lorsque deux pions occupent la même tuile.

- **Tuiles fixes** : nous ne stockons pas si une tuile est fixe ou non dans le modèle car nous avons estimé que cette contrainte était déjà  forcée par notre vue

---

## Problèmes / Améliorations Nécessaires

- **Gestion des mouvements des joueurs** : La principale difficulté rencontrée réside dans la gestion des déplacements des joueurs, qui n’a pas pu être résolue par manque de temps.

  Le problème semble provenir des **inputs des tuiles**, qui ne correspondent pas à celles affichées lors des tentatives de débogage. Par conséquent, le joueur peut parfois traverser des murs à l'affichage.
