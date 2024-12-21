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

    public int getLastTileIndex(){
        return _lastTileIndex;
    }

    public Goal getPlayerCurrentGoal(int indexP){
        return _players.get(indexP).getCurrentGoal();
    }
    public Goal getPlayerNextGoal(int indexP) {
        return _players.get(indexP).getNextGoal();
    }
    public int getPlayerNbGoalsDone(int indexP) {
        return _players.get(indexP).getNbGoalsDone();
    }

    public Direction getLastMoveDirection(){
        return _lastMoveDirection;
    }

    public boolean tileHasBeenPlaced(){
        return _tilePlaced;
    }

    public void moveLine(int index, Direction direction){
        _boardGame.moveLine(index,direction);
        movePlayerWithLine(index,direction);
        _lastTileIndex = index;
        _lastMoveDirection = direction;
        _tilePlaced = true;
    }

    private void movePlayerWithLine(int index, Direction direction){
        for (Player p: _players) {
            int[] coord = p.getPosition();
            if (direction == Direction.LEFT ){
                if (index == coord[0] ) {
                    coord[1] = (coord[1] + 1)%7;
                    p.move(coord);
                }
            }
            else if (direction == Direction.RIGHT){
                if (index == coord[0] ) {
                    coord[1] = (coord[1] + 6)%7;
                    p.move(coord);
                }
            }
            else if (direction == Direction.BOTTOM){
                if (index == coord[1] ) {
                    coord[0] = (coord[0] + 6)%7;
                    p.move(coord);
                }
            }
            else if (direction == Direction.TOP){
                if (index == coord[1] ) {
                    coord[0] = (coord[0] + 1)%7;
                    p.move(coord);
                }
            }
        }
    }

    public void nextPlayerTurn(){
        //Si l'objectif du joueur correspond à l'objectif sur lequel il se trouve à la fin de son tour, on le met a jour
        if (_boardGame.getTileAt(_players.get(_currentPlayer).getPosition()).getGoal() == _players.get(_currentPlayer).getCurrentGoal()){
            _players.get(_currentPlayer).nextGoal();
        }
        _currentPlayer = (_currentPlayer + 1)%4;
        _tilePlaced = false;
        notifyNextPlayerTurn();
    }

    public Goal getTileGoal(Tile tile){
        return tile.getGoal();
    }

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

    public void rotateOutTile(){
        _boardGame.rotateOutTile();
    }

    public void addGameObserver(GameObserver observer){
        _observers.add(observer);
    }

    private void notifyNextPlayerTurn(){
        for (GameObserver observer: _observers) {
            observer.reactToNextPlayerTurn(_players.get(_currentPlayer), _boardGame.getOutTile());
        }
    }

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
