# Rapport rendu 1

## Choix de conception
Une **architecture MVC** organise le code en trois parties : le Modèle qui gère la logique du jeu (labyrinthe, déplacements, règles); la Vue qui affiche le plateau et l'interface des joueurs; et le Contrôleur qui fait le lien entre la vue et le modèle et vérifie ses demandes avant d'opérer les mises à jour. Cette séparation rend le code plus clair et facile à modifier, notamment pour ajouter des règles ou changer l'interface. Elle aide à séparer les responsabilités.
### Modèle
#### Classes :
- **Game** :  Comprenant la liste des joueurs ainsi que le plateau de jeu cette classe s'occupe de la gestion globale du jeu comprenant les tours des joueurs et la condition de fin d'une partie.
- **BoardGame** : Représentation du plateau de jeu grâce à un tableau 2d de tuiles ainsi qu'une tuile stockée représentant celle à placer à chaque début de tour.
- **Tile** : Tuiles du jeu possédant des coordonnées, une orientation, ainsi qu'un tableau de booléens qui représente chaque côté de la tuile pour savoir si elle est ouverte ou non (si un joueur peut y passer).
- **TileFactory** : Factory méthode pour la creation des différentes tuiles selon leurs orientations.
- **Player** : Représentant un joueur elle possède sa position (coordonnées) et les listes de ses objectifs à atteindre et non atteints.
- **PlayerFactory** : Une factory méthode ayant pour but de différencier la création des 4 joueurs car chacun a une position initiale sur le plateau différente.

#### Interfaces :
- **PlayerObserver** : Observe le joueur pour gérer l'affichage des objectifs et les mouvements de celui-ci.
- **TileObserver** : Observe les tuiles pour réagir lors d'ajout et donc de mouvement dans le plateau.

#### Enumérations :
Nous avons choisi d'utiliser plusieurs énumérations afin d'améliorer la lisibilité du code
- **Direction** : directions utilisées dans les classes pour gérer l'orientation des tuiles ou encore le déplacement du joueur / des tuiles.
- **Goal** : tous les goals présents dans le jeu : sur le plateau et dans la liste des joueurs.
- **Type** : 3 types de tuiles possibles dans le jeu.

### Controller
#### Classes :
- **BoardGameController** : Pour le moment est destiné à faire l'intermédiaire entre le model et la vue mais sera peut-être divisé en plusieurs classes de controlleurs à l'avenir pour séparer les interactions liés au jeu en lui même, au joueur et aux tuiles du plateau.
 
### Vue
#### Classes :
- **DisplayBoard** : Affichage du plateau comprenant les tuiles du tableau de 7*7, les boutons pour placer une tuile, les icônes des joueurs, la tuile supplémentaire et des boutons de déplacements des pions.
- **DisplayPlayer** : Affichage du prochain objectif de chaque joueur et le nombre d'objectifs récupérés/restants.


## Patrons de conception
Nous avons pour le moment reperé deux design patterns pertinents pour ce projet.
- **Observer** : Permet à nos interfaces de réagir aux modifications du modèles sans créer d'interdépendance.
- **Factory** : Nous permet de facilement instancier les tuiles et les joueurs en fonction de types prédéfinis de tuiles et de joueurs que nous voulons.


## Implémentation