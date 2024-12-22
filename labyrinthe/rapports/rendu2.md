# Rapport rendu 2

## Fonctionnalités
1. Génération des tuiles avec une orientation aléatoire (niveau 2)
2. Plateau généré avec certaines tuiles fixent et d'autres aléatoires (niveau 3)
3. Objectifs placés de façon aléatoire mais pas sur les cases du départ des joueurs (niveau 3)
4. Objectifs distribués de façon aléatoire
5. Le déplacement des pions n'est pas possible dans notre jeu...
6. Les lignes/colonnes de tuiles peuvent se déplacer comme dans le jeu (une sur deux). Il est interdit de faire un déplacement inverse au tour précédent et un joueur sur la case sortie est éjecté à l'opposé (niveau 4)
7. Les objectifs fonctionnent théoriquement mais comme nos joueurs ne peuvent pas se déplacer ils ne peuvent pas être récupérés.
8. Un bouton de fin du tour permet de finir le tour d'un joueur et de passer au suivant.
9. Lorsqu'un joueur à trouvé tous ses objectifs et est revenu à son spawn le jeu affiche une frame de fin de partie avec le vainqueur inscrit.
Bonus 1 : La tuile supplémentaire peut être tournée dans à 90° par un clic sur un bouton.

## Evolution des choix de conception
### Vue
- Pour la vue nous avons décidé de mieux séparer les différentes parties du jeu en ajoutant en plus des parties board et players, une classe qui gère les contrôles (fin du tour et actions du joueur), une classe pour afficher la fin du jeu, ainsi qu'une dernière classe regroupant les quatre autres.
### Modèle
- Comme des displays ont été ajoutés pour séparer l'affichage nous avons également créé de nouveaux observers : le BoardObserver qui s'occupe du mouvement des lignes de tuiles et le GameObserver, qui gère les tours.

Le TileObserver observe donc les tuiles pour leur rotation, tandis que le PlayerObserver surveille les joueurs pour leurs mouvements et la gestion de leurs objectifs.

- Le principal changement que nous avons opéré depuis le premier rendu concerne la manière dont nous gérons les coordonnées des tuiles. Celles-ci ne sont désormais plus stockées dans Tile mais uniquement via leur position dans le tableau du BoardGame.

Nous avons effectué ce changement pour éviter la duplication de variables pour une même donnée, ce qui aurait pu entraîner des problèmes si nous oubliions de mettre à jour les deux à chaque modification.

- Sur le même principe de suppression de la duplication d'informations, nous avons choisi de retirer l'attribut orientation de Tile pour déterminer sa direction. À la place, nous avons introduit une méthode getOrientation(), qui renvoie la direction en fonction de son tableau d'inputs.

- Le Player possède désormais un identifiant (id) permettant de reconnaître et de différencier chaque joueur.

### Controlleur
- Nous n'avons finalement pas opté pour la séparation du contrôleur et avons conservé un unique GameController, qui possède le Game en tant qu'attribut.

Ce choix est lié au fait que nous n'avons pas un grand nombre de méthodes de contrôle. Nous estimons donc qu'une séparation n'est pas nécessaire, d'autant plus qu'avec un attribut game le contrôleur peut accéder à toutes les méthodes nécessaires.

## Problèmes / amélioration nécessaire

- La principale difficulté rencontrée concerne la gestion des mouvements du joueur, que nous n'avons pas pu résoudre par manque de temps.

Notre problème semble provenir des inputs des tuiles, qui ne correspondent pas à celles affichées lorsque nous essayons de déboguer.
Par conséquent, le joueur pourrait "traverser des murs" à l'affichage.