package model;

import java.util.ArrayList;

public class Game {
    private ArrayList<Player> _players; //La liste de tous les joueurs
    private BoardGame _boardGame; //Le plateau du jeu
    private int _currentPlayer; //Index du joueur du tour courant
    private int _lastTileLocation; //colone ou ligne du dernier mouvement qui a été joué
    private Direction _lastMoveDirection; //Direction du dernier mouvement qui a été fait
    private boolean _tilePlaced; //True si une tuile a deja ete placee durant le tour courant, false sinon
    private ArrayList<GameObserver> _observers;


    public Game(){
        //Creation des joueurs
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

        //premier joueur
        _currentPlayer = 0 ;

        //variables de stockage du tour précédent (aucun)
        _lastTileLocation = -1;
        _lastMoveDirection = Direction.NONE;
        _tilePlaced = false;

        //observeurs
        _observers = new ArrayList<>();
    }

    public int getCurrentPlayer(){
        return _currentPlayer;
    }

    public int getLastTileLocation(){
        return _lastTileLocation;
    }

    public Direction getLastMoveDirection(){
        return _lastMoveDirection;
    }

    public boolean tileHasBeenPlaced(){
        return _tilePlaced;
    }

    public void nextPlayerTurn(){
        _currentPlayer = (_currentPlayer + 1)%4;
        _tilePlaced = false;
        notifyNextPlayerTurn();
    }
    public void addGameObserver(GameObserver observer){
        _observers.add(observer);
    }

    private void notifyNextPlayerTurn(){
        for (GameObserver observer: _observers) {
            observer.reactToNextPlayerTurn();
        }
    }


}
