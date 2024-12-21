package controller;

import model.*;

public class BoardGameController {
    private Game _game ;

    public BoardGameController(Game game){
        _game = game;
    }

    public void moveLine(int index, Direction direction) {
        if (index < 0 || index > 6)
            return;
        //else if (_game.tileHasBeenPlaced())
            // return;
        Direction oppositeDir = switch (direction) {
            case TOP -> Direction.BOTTOM;
            case RIGHT -> Direction.LEFT;
            case BOTTOM -> Direction.TOP;
            case LEFT -> Direction.RIGHT;
        };
        if (oppositeDir == _game.getLastMoveDirection() && index == _game.getLastTileIndex())
            return ;
        _game.moveLine(index,direction);
    }

    public void rotate(){
        _game.rotateOutTile();
    }


    public void movePlayer(Direction direction){
        if (_game.tileHasBeenPlaced() && direction != null){
            _game.movePlayer(direction);
        }
    }

    public void endTurn(){
        if (_game.tileHasBeenPlaced()){
            _game.nextPlayerTurn();
        }
    }

    public Goal getNextGoal(int index){
        if (index >= 0 && index <= 3){
            return _game.getPlayerNextGoal(index);
        }
        return null;
    }

    public Goal getTileGoal(Tile tile){
        return _game.getTileGoal(tile);
    }

    public Goal getCurrentGoal(int index){
        if (index >= 0 && index < 4){
            return _game.getPlayerCurrentGoal(index);
        }
        return null;
    }

    public  int getNbGoalsDone(int index){
        if (index >= 0 && index < 4) {
            return _game.getPlayerNbGoalsDone(index);
        }
        return -1;
    }

    public int getCurrentPlayerNum(){
        return  _game.getcurrentPlayerIndex() + 1;
    }

    public BoardGame getBoardGame(){
        return _game.getBoardgame();
    }

    public Tile getOutTile() {
        return _game.getBoardgame().getOutTile();
    }

    public Tile getTileAt(int[] coord) {
        return _game.getBoardgame().getTileAt(coord);
    }

    public Type getType(Tile tile) {
        return tile.getType();
    }

    public Direction getDirection(Tile tile) {
        return tile.getOrientation();
    }

    public Goal getGoal(Tile tile) {
        return tile.getGoal();
    }
}
