package model;

import java.util.ArrayList;

public class Game {
    private ArrayList<Player> _players;
    private BoardGame _boardGame;
    private Player _currentPlayer;
    private int _lastTileLocation;
    private Direction _lastMoveDirection;
    private boolean _tilePlaced;
    private boolean _endTurn;

    public Game(){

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


}
