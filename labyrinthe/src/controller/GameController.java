package controller;

import model.*;

public class GameController {
    private final Game _game ;

    /**
     * cree un controlleur pour un jeu
     * @param game le jeu que doit controller ce controlleur
     */
    public GameController(Game game){
        _game = game;
    }

    /**
     * fait deplacer une ligne dans le modele si les index sont corrects,
     * qu'aucune tuile n'a été placée durant cette partie et que le mouvement
     * n'est pas le mouvement inverse du mouvement précédent
     * @param index l'index de la ligne ou colonne a faire coulisser
     * @param direction la direction de la fleche
     */
    public void moveLine(int index, Direction direction) {
        if (index < 0 || index > 6)
            return;
        else if (_game.tileHasBeenPlaced())
            return;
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

    /**
     * permet de faire tourner la tuile non placee
     */
    public void rotate(){
        _game.rotateOutTile();
    }


    /**
     * permet de bouger le joueur si la tuile a deja ete placée
     * et que la direciton est valide
     * @param direction la direction de la fleche
     */
    public void movePlayer(Direction direction){
        if (_game.tileHasBeenPlaced() && direction != null){
            _game.movePlayer(direction);
        }
    }

    /**
     * met fin au tour actuel pour passer au suivant si une tuile a été jouée
     */
    public void endTurn(){
        if (_game.tileHasBeenPlaced()){
            _game.nextPlayerTurn();
        }
    }

    /**
     * recupere le goal actuel du joueur d'index index
     * @param index l'index du joueur
     * @return son objectif actuel s'il en a encore un, null sinon ou si l'index est invalide
     */
    public Goal getCurrentGoal(int index){
        if (index >= 0 && index < 4){
            return _game.getPlayerCurrentGoal(index);
        }
        return null;
    }

    /**
     * recupere le nombre d'objectifs validés par un joueur
     * @param index son index
     * @return le nombre d'objectifs qu'il a validé si l'index est valide, -1 sinon
     */
    public int getNbGoalsDone(int index){
        if (index >= 0 && index < 4) {
            return _game.getPlayerNbGoalsDone(index);
        }
        return -1;
    }

    /**
     * @return l'identifiant du joueur dont c'est le tour
     */
    public int getCurrentPlayerId(){
        return  _game.getCurrentPlayerId() ;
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
