# Rapport rendu 1

## Choix de conception
Une architecture MVC organise le code en trois parties : le Modèle qui gère la logique du jeu (labyrinthe, déplacements, règles); la Vue qui affiche le plateau et l'interface des joueurs; et le Contrôleur qui met à jour la partie selon les actions des joueurs. Cette séparation rend le code plus clair et facile à modifier, notamment pour ajouter des règles ou changer l'interface.
### Modèle
#### Classes :
- **Game** :  Comprenant la liste des joueurs ainsi que le plateau de jeu cette classe s'occupe de la gestion globale du jeu comprenant les tours des joueurs et la condition de fin d'une partie.
- **Player** : Représentant un joueur elle possède sa position (coordonnées) et les listes de ses objectifs à atteindre et non atteints.
- **PlayerFactory** : Une factory méthode ayant pour but de différencier la création des 4 joueurs car chacun a une position initiale sur le plateau différente.
- **BoardGame** : Représentation du plateau de jeu grâce à un tableau 2d de tuiles ainsi qu'une tuile stockée représentant celle à placer à chaque début de tour.
- **Tile** : Tuiles du jeu possédant des coordonnées, une orientation, ainsi qu'un tableau de booléens qui représente chaque côté de la tuile pour savoir si elle est ouverte ou non (si un joueur peut y passer).
- **TileFactory** : Factory méthode pour la creation des différentes tuiles selon leurs orientations.

#### Interfaces :
- **PlayerObserver** : Observe le joueur pour gérer l'affichage des objectifs et les mouvements de celui-ci.
- **TileObserver** : Observe les tuiles pour réagir lors d'ajout et donc de mouvement dans le plateau.

#### Enumérations :
- **Direction** : directions utilisées dans les classes pour gérer l'orientation des tuiles ou encore le déplacement du joueur / des tuiles.
- **Goal** : tous les goals présents dans le jeu : sur le plateau et dans la liste des joueurs.
- **Type** : 3 types de tuiles possibles dans le jeu.

### Controller
#### Classes :
- **BoardGameController** : Pour le moment gère est destiné à faire l'intermédiaire entre le model et la vue mais sera sûrement divisé en plusieurs classes de controlleurs à l'avenir pour séparer les interactions liés au jeu en lui même, au joueur et aux tuiles du plateau.
 
### Vue
- **DisplayBoard** : Affichage du plateau comprenant les tuiles du tableau de 7*7, la tuile de rechange et les icônes des joueurs.
- **DisplayPlayer** : Affichage des trophées des joueurs, des boutons de déplacements, de la tuile supplémentaire.

## Implémentation