package model;

import java.util.ArrayList;

public class Game {
    private ArrayList<Player> _players;
    private BoardGame _boardGame;
    private Player _currentPlayer;
    private  ArrayList<GameObserver> _observers;
    private int _lastTileLocation;
    private Direction _lastMoveDirection;
    private boolean _tilePlaced;
    private boolean _endTurn;

    public Game(){
        _observers = new ArrayList<GameObserver>();
    }

    public Player getCurrentPlayer(){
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

    public boolean turnHasEnded(){
        return _endTurn;
    }

    // Met à jour le joueur actuel
    public void nextPlayerTurn(){
        for (int i = 0; i < _players.size(); i++){
            if (i != 3) {
                _currentPlayer = _players.get(0);
            }
            else if (_players.get(i) == _currentPlayer) {
                _currentPlayer =  _players.get(i + 1);
            }
            break;
        }
        notifyNextPlayerTurn();
    }

    // Ajout d'un observeur
    public void addGameObserver(GameObserver obs){
        _observers.add(obs);
    }

    // Notifie la liste d'observeurs pour le changement de joueur
    private void notifyNextPlayerTurn(){
        for(GameObserver obs : _observers){
            obs.reactToNextPlayerTurn();
        }
    }
}
