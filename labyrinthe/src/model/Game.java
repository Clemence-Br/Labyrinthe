package model;

import view.DisplayBoard;
import view.DisplayControls;
import view.DisplayEnd;
import view.DisplayPlayers;

import java.util.ArrayList;

public class Game {
    private ArrayList<Player> _players; //La liste de tous les joueurs
    private BoardGame _boardGame; //Le plateau du jeu
    private int _currentPlayer; //Index du joueur du tour courant
    private int _lastTileIndex; //colone ou ligne du dernier mouvement qui a été joué
    private Direction _lastMoveDirection; //Direction du dernier mouvement qui a été fait
    private boolean _tilePlaced; //True si une tuile a deja ete placee durant le tour courant, false sinon
    private ArrayList<GameObserver> _observers;

    /**
     * Cree un jeu Game
     */
    public Game(){
        //Creation du plateau
        _boardGame = new BoardGame();

        //Creation des joueurs
        makeAllPlayers();

        //premier joueur
        _currentPlayer = 0 ;

        //variables de stockage du tour précédent (aucun)
        _lastTileIndex = -1;
        _lastMoveDirection = null;
        _tilePlaced = false;

        //observeurs
        _observers = new ArrayList<>();
    }

    public BoardGame getBoardgame() {
        return _boardGame;
    }

    /**
     * @return l'index du joueur dont c'est le tour dans la liste des joueurs
     */
    public int getcurrentPlayerIndex(){
        return _currentPlayer;
    }

    /**
     * cree 4 joueurs, un dans chaque angle
     */
    private void makeAllPlayers(){
        PlayerFactory pf = new PlayerFactory();
        Player leftUp = pf.createPlayerLeftUp();
        Player rightUp = pf.createPlayerRightUp();
        Player rightDown = pf.createPlayerRightDown();
        Player leftDown = pf.createPlayerLeftDown();
        _players = new ArrayList<>();
        _players.add(leftUp);
        _players.add(rightUp);
        _players.add(rightDown);
        _players.add(leftDown);
    }

    /**
     * @return l'index (int compris entre 0 et 6) de la ligne ou colonne de la derniere tuile deplacee
     */
    public int getLastTileIndex(){
        return _lastTileIndex;
    }

    /**
     * recupere le goal en cours du joueur d'index indexP dans la liste des joueurs
     * @param indexP l'index du joueur (compris entre 0 et 3) dans la liste de joueuers _players
     * @return Goal l'objectif en cours de ce joueur
     */
    public Goal getPlayerCurrentGoal(int indexP){
        return _players.get(indexP).getCurrentGoal();
    }

    /**
     * recupere le prochain goal du joueur d'index indexP dans la liste des joueurs
     * @param indexP l'index du joueur (compris entre 0 et 3) dans la liste de joueuers _players
     * @return Goal le prochain objectif de ce joueur
     */
    public Goal getPlayerNextGoal(int indexP) {
        return _players.get(indexP).getNextGoal();
    }

    /**
     * recupere le nombre de goal validés par le joueur d'index indexP dans la liste des joueurs
     * @param indexP l'index du joueur (compris entre 0 et 3) dans la liste de joueuers _players
     * @return le nombre d'objectifs que ce joueur a deja validé
     */
    public int getPlayerNbGoalsDone(int indexP) {
        return _players.get(indexP).getNbGoalsDone();
    }

    /**
     * @return la direction du dernier mouvement effectué sur le plateau
     */
    public Direction getLastMoveDirection(){
        return _lastMoveDirection;
    }

    /**
     * @return true si le joueur à deja placé sa tuile durant le tour courant, false sinon
     */
    public boolean tileHasBeenPlaced(){
        return _tilePlaced;
    }

    /**
     * deplace une rengee de tuiles du plateau
     * @param index l'index de la ligne ou colonne à déplacer (entre 0 et 6 compris)
     * @param direction la direction souhaitée du mouvement
     */
    public void moveLine(int index, Direction direction){
        _boardGame.moveLine(index,direction);
        movePlayerWithLine(index,direction);
        _lastTileIndex = index;
        _lastMoveDirection = direction;
        _tilePlaced = true;
    }

    /**
     * deplace tous les joueurs qui sont sur une certaine ligne dans une direction
     * @param index l'index de la ligne ou colonne
     * @param direction la direction du mouvement
     */
    private void movePlayerWithLine(int index, Direction direction){
        for (Player p: _players) {
            int[] coord = p.getPosition();
            if (direction == Direction.LEFT ){ //de gauche à droite
                if (index == coord[0] ) { //si il se trouve sur la ligne
                    coord[1] = (coord[1] + 1)%7;
                    p.move(coord);
                }
            }
            else if (direction == Direction.RIGHT){ //de droite à gauche
                if (index == coord[0] ) {
                    coord[1] = (coord[1] + 6)%7;
                    p.move(coord);
                }
            }
            else if (direction == Direction.BOTTOM){ // de bas en haut
                if (index == coord[1] ) {
                    coord[0] = (coord[0] + 6)%7;
                    p.move(coord);
                }
            }
            else if (direction == Direction.TOP){ //d e haut en bas
                if (index == coord[1] ) {
                    coord[0] = (coord[0] + 1)%7;
                    p.move(coord);
                }
            }
        }
    }

    /**
     * passe au tour du joueur suivant et fait les mises à jour nécéssaires
     */
    public void nextPlayerTurn(){
        //Si l'objectif du joueur correspond à l'objectif sur lequel il se trouve à la fin de son tour, on le met a jour
        if (_boardGame.getTileAt(_players.get(_currentPlayer).getPosition()).getGoal() == _players.get(_currentPlayer).getCurrentGoal()){
            _players.get(_currentPlayer).nextGoal();
        }
        _currentPlayer = (_currentPlayer + 1)%4; //on prends le joueur suivant
        _tilePlaced = false; //on reinitialise le tour
        notifyNextPlayerTurn();
    }

    /**
     * recupere le goal d'une certaine tuile
     * @param tile la tuile pour laquelle on veut l'obtenir
     * @return Goal le goal de la tuille, peut etre null
     */
    public Goal getTileGoal(Tile tile){
        return tile.getGoal();
    }

    /**
     * deplace le joueur d'une case dans une direction
     * @param direction la direction de laquelle le joueur vient
     */
    public void movePlayer(Direction direction) {
        //on recupere la tuile sur laquell on est
        Tile current = _boardGame.getTileAt(_players.get(_currentPlayer).getPosition());
        //On cherche les coordonees de la case ou le joueur veut se rendre
        int[] nextCoord = new int[2];
        nextCoord[0] = _players.get(_currentPlayer).getPosition()[0];
        nextCoord[1] = _players.get(_currentPlayer).getPosition()[1];
        Direction otherDirection ;
        switch (direction) {
            case TOP -> {
                System.out.println("On monte");
                nextCoord[0] = (nextCoord[0]+6)%7 ;
                otherDirection = Direction.BOTTOM;
            }
            case LEFT -> {
                System.out.println("On va vers la  gauche");
                nextCoord[1] = (nextCoord[1]+6)%7;
                otherDirection = Direction.RIGHT;
            }
            case BOTTOM -> {
                System.out.println("On descend");

                nextCoord[0] = (nextCoord[0]+1)%7;
                otherDirection = Direction.TOP;
            }
            default -> {
                System.out.println("On va vers la droite");

                nextCoord[1] = (nextCoord[1]+1)%7;
                otherDirection = Direction.LEFT;
            }
        }

        //On cherche la tuile correspondante
        Tile nextTile = _boardGame.getTileAt(nextCoord);

        System.out.println("current.doesPathCrossSide("+direction+")"+":"+current.doesPathCrossSide(direction));
        System.out.println("nextTile.doesPathCrossSide("+otherDirection+")"+":"+nextTile.doesPathCrossSide(otherDirection));

        //Puis on regarde si un chemin permet de s'y rendre
        if (current.doesPathCrossSide(direction) && nextTile.doesPathCrossSide(otherDirection)) {
            System.out.println("=> ok");
            _players.get(_currentPlayer).move(nextCoord);
        }
        _boardGame.displayBoard();
    }

    /**
     * fait tourner la tuile non placee de 90 degres dans le sens horaire
     */
    public void rotateOutTile(){
        _boardGame.rotateOutTile();
    }

    /**
     * ajoute un observer au jeu
     * @param observer l'observeur a ajouter
     */
    public void addGameObserver(GameObserver observer){
        _observers.add(observer);
    }

    /**
     * notifie tous les observeurs lorsqu'on passe au tour suivant
     */
    private void notifyNextPlayerTurn(){
        for (GameObserver observer: _observers) {
            observer.reactToNextPlayerTurn(_players.get(_currentPlayer), _boardGame.getOutTile());
        }
    }

    /**
     * ajoute les observeurs à toutes les classes observables du jeu
     * @param dc DisplayControls la classe qui affiche les controles (deplacement du joueur et fin du tour)
     * @param db DisplayBoard la classe qui affiche le plateau
     * @param dp DisplayPlayer la classe qui affiche les informations sur les joueurs (objectifs)
     * @param de DisplayEnd la classe qui affiche le gagnant du jeu
     */
    public void addAllObservers(DisplayControls dc, DisplayBoard db, DisplayPlayers dp, DisplayEnd de){
        addGameObserver(dc);
        _boardGame.addBoardObserver(db);
        for (Player p: _players) {
            p.addPlayerObserver(db);
            p.addPlayerObserver(dp);
            p.addPlayerObserver(de);
        }
        for (int i = 0 ; i < 7 ; i ++){
            for (int j = 0 ; j < 7 ; j ++){
                _boardGame.getTileAt(new int[]{i,j}).addTileObserver(db);
            }
        }
        _boardGame.getOutTile().addTileObserver(db);
    }
}
