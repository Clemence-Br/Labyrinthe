package model;

import java.util.ArrayList;
import java.util.Collections;

public class BoardGame {
    private Tile[][] _tiles; // à mettre en private par la suite (juste pour tester dans le main)
    private Tile _outTile; // idem
    private ArrayList<BoardObserver> _observers;

     BoardGame(){
        _tiles = new Tile[7][7];
        _outTile = null;
        _observers = new ArrayList<>();
        makeAllTiles();
    }

    /**
     * cree les 50 tuiles du plateau, les melange aleatoirement et les place
     */
    private void makeAllTiles(){
        TileFactory factory = new TileFactory();
        ArrayList<Tile> tiles = new ArrayList<>();

        //on cree toutes les tuiles
        for (int i = 0; i < 16; i++)
            tiles.add(factory.createTileAngle());
        for (int i = 0; i < 6; i++)
            tiles.add(factory.createTileT());
        for (int i = 0; i < 12; i++)
            tiles.add(factory.createTileStraight());

        Collections.shuffle(tiles);  // Mélange des tuiles

        //on donne les objectifs
        Goal[] goals = Goal.values();
        for (int i = 0 ; i < 24 ; i ++)
            tiles.get(i).setGoal(goals[i]);
        Collections.shuffle(tiles);

        addFixedTiles(tiles);

        // remplissage du plateau
        placeTilesInBoard(tiles);
    }

    /**
     * Insere les tuiles fixes du plateau dans la liste des tuiles du plateau
     * @param tiles la liste de départ (=34 tiles)
     * @return La liste completee de tuiles
     */
    private ArrayList<Tile> addFixedTiles(ArrayList<Tile> tiles){
        TileFactory tf = new TileFactory();
        tiles.add(0,tf.createTileAngle(Direction.RIGHT));
        tiles.get(0).setGoal(Goal.START_BLUE);
        tiles.add(2,tf.createTileT(Direction.TOP));
        tiles.add(4,tf.createTileT(Direction.TOP));
        tiles.add(6,tf.createTileAngle(Direction.TOP));
        tiles.get(6).setGoal(Goal.START_YELLOW);
        tiles.add(14,tf.createTileT(Direction.RIGHT));
        tiles.add(16,tf.createTileT(Direction.TOP));
        tiles.add(18,tf.createTileT(Direction.LEFT));
        tiles.add(20,tf.createTileT(Direction.LEFT));
        tiles.add(28,tf.createTileT(Direction.RIGHT));
        tiles.add(30,tf.createTileT(Direction.RIGHT));
        tiles.add(32,tf.createTileT(Direction.BOTTOM));
        tiles.add(34,tf.createTileT(Direction.LEFT));
        tiles.add(42,tf.createTileAngle(Direction.BOTTOM));
        tiles.get(42).setGoal(Goal.START_GREEN);
        tiles.add(44,tf.createTileT(Direction.BOTTOM));
        tiles.add(46,tf.createTileT(Direction.BOTTOM));
        tiles.add(48,tf.createTileAngle(Direction.LEFT));
        tiles.get(48).setGoal(Goal.START_RED);

        return tiles;
    }

    /**
     * recupere une tuile qui se trouve a une position
     * @param coord int[x,y] les coordonnées de la tuile (int entre 0 et 6)
     * @return la tuile actuellement à cette position
     */
    public Tile getTileAt(int[] coord){
        int x = coord[0];
        int y = coord[1];
        return _tiles[x][y];
    }

    /**
     * @return la Tile qui est en dohors du plateau
     */
    public Tile getOutTile(){
        return _outTile;
    }

    /**
     * fait tourner la Tile en dehors du plateau de 90 degres dans le sens horaire
     */
    void rotateOutTile(){
        _outTile.rotate();
    }

    /**
     * deplace les tuiles d'une colonne ou d'une ligne dans une direction
     * @param index l'index de la ligne ou colonne a faire coulisser (compris entre 0 et 6)
     * @param direction la direction Direction du mouvement
     */
     void moveLine(int index, Direction direction){
        Tile nextOut = _outTile;
        switch (direction) {
            case TOP -> { // On se déplace de haut en bas
                nextOut = _tiles[index][6];
                for (int i = 6 ; i > 0 ; i--) {
                    _tiles[index][i] = _tiles[index][i-1];
                }
                _tiles[index][0]=_outTile;
            }
            case RIGHT -> { // On se déplace de droite à gauche
                nextOut = _tiles[0][index];
                for (int i = 0 ; i < 6 ; i++) {
                    _tiles[i][index] = _tiles[i + 1][index];
                }
                _tiles[6][index]=_outTile;
            }
            case BOTTOM -> { // On se déplace de bas en haut
                nextOut = _tiles[index][0];
                for (int i = 0 ; i < 6 ; i++) {
                    _tiles[index][i] = _tiles[index][i+1];
                }
                _tiles[index][6]=_outTile;
            }
            case LEFT -> { // On se déplace de gauche à droite
                nextOut = _tiles[6][index];
                for (int i = 6 ; i > 0 ; i--) {
                    _tiles[i][index] = _tiles[i - 1][index];
                }
                _tiles[0][index]=_outTile;
            }
        }
        _outTile = nextOut; //On met à jour la out tile
        notifyMoveTiles(index,direction);
    }

    /**
     * place une liste de toutes les tuiles dans l'ordre sur le plateau
     * @param tiles les 50 tile du jeu
     */
    private void placeTilesInBoard(ArrayList<Tile> tiles){
        if (tiles.size()>=50){
            for (int i = 0 ; i < 7 ; i++){
                for (int j = 0 ; j < 7 ; j++){
                    _tiles[i][j] = tiles.remove(0);
                }
            }
            _outTile = tiles.remove(0);
        }
    }

    /**
     * ajoute un observer au BoardGame
     * @param observer le BoardObserver à ajouter
     */
    public void addBoardObserver(BoardObserver observer){
        _observers.add(observer);
    }

    /**
     * notifie touts les observers du plateau lorsqu'une ligne de tuiles bouge
     * @param index l'index de la ligne ou colonne ou il y a le mouvement (int entre 0 et 6)
     * @param direction la direction Direction du mouvement
     */
    private void notifyMoveTiles(int index, Direction direction){
        for (BoardObserver observer: _observers) {
            observer.reactToIsMoved(index, direction);
        }
    }

    /************************** Méthodes provisoires pour tester le plateau dans le terminal*********************/
    /**
     * Affiche le plateau en console avec des caractères représentant les tuiles
     */
    public void displayBoard() {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                Tile tile = getTileAt(new int[]{x, y});
                if (tile != null) {
                    System.out.print(getTileSymbol(tile) + " ");
                } else {
                    System.out.print("   "); // Espace vide pour les cases sans tuiles
                }
            }
            System.out.println();
        }
        System.out.println("Tuile supplémentaire : " + getTileSymbol(_outTile));
    }

    /**
     * Symbole correspondant aux inputs
     */
    private static String getTileSymbol(Tile tile) {
        if (tile.getType() == Type.T && tile.getOrientation() == Direction.TOP) return "┣";
        if (tile.getType() == Type.T && tile.getOrientation() == Direction.RIGHT) return "┳";
        if (tile.getType() == Type.T && tile.getOrientation() == Direction.BOTTOM) return "┫";
        if (tile.getType() == Type.T && tile.getOrientation() == Direction.LEFT) return "┻";

        if (tile.getType() == Type.ANGLE && tile.getOrientation() == Direction.TOP) return "┗";
        if (tile.getType() == Type.ANGLE && tile.getOrientation() == Direction.RIGHT) return "┏";
        if (tile.getType() == Type.ANGLE && tile.getOrientation() == Direction.BOTTOM) return "┓";
        if (tile.getType() == Type.ANGLE && tile.getOrientation() == Direction.LEFT) return "┛";

        if (tile.getType() == Type.STRAIGHT && tile.getOrientation() == Direction.TOP || tile.getOrientation() == Direction.BOTTOM) return "┃";
        if (tile.getType() == Type.STRAIGHT && tile.getOrientation() == Direction.RIGHT || tile.getOrientation() == Direction.LEFT) return "━";

        return "N";
    }
}
