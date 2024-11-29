package model;

public class GameTurn {
    private Player _currentPlayer;
    private int _lastTileLocation;
    private Direction _lastMoveDirection;
    private boolean _tilePlaced;
    private boolean _endTurn;

    public GameTurn(){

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
