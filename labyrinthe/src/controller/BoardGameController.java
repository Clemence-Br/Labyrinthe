package controller;

import model.Direction;
import model.Game;
import model.Goal;

public class BoardGameController {
    private Game _game ;

    public BoardGameController(Game game){
        _game = game;
    }

    public void moveLine(int index, Direction direction) {
        if (index < 0 || index > 6){return;}
        else if (_game.tileHasBeenPlaced()) { return; }
        Direction oppositeDir = switch (direction) {
            case TOP -> Direction.BOTTOM;
            case RIGHT -> Direction.LEFT;
            case BOTTOM -> Direction.TOP;
            case LEFT -> Direction.RIGHT;
        };
        if (oppositeDir == _game.getLastMoveDirection() && index == _game.getLastTileIndex()) {
            return ;
        }
        _game.moveLine(index,direction);
    }

    public void rotate(){
        _game.rotateOutTile();
    }


    public void movePayer(Direction direction){
        if (_game.tileHasBeenPlaced()){
            movePayer(direction);
        }
    }

    public void endTurn(){
        if (_game.tileHasBeenPlaced()){
            _game.nextPlayerTurn();
        }
    }

    public Goal getNextGoal(int index){
        if (index >= 0 && index < 3){
            return _game.getPlayerNextGoal(index);
        }
        return null;
    }

    public Goal getCurrentGoal(int index){
        return _game.getPlayerCurrentGoal(index);
    }

    public  int getNbGoalsDone(int index){
        if (index >= 0 && index < 4) {
            return _game.getPlayerNbGoalsDone(index);
        }
        return -1;
    }

    public String getCurrentPlayerName(){
        int indexPlayer = _game.getcurrentPlayerIndex();
        switch (indexPlayer){
            case 0 : return "Joueur 1";
            case 1 : return "Joueur 2";
            case 2 : return "Joueur 3";
            case 3 : return "Joueur 4";
            default: return "Inconnu";
        }
    }
}
