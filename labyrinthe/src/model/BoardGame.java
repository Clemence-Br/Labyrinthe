package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Collections;

public class BoardGame {
    public Tile[][] _tiles; // à mettre en private par la suite (juste pour tester dans le main)
    public Tile _outTile; // idem

    public BoardGame(){
        _tiles = new Tile[7][7];
        _outTile = null;
        makeAllTiles();
    }

    /**
     * cree les 50 tuiles du plateau, les melange aleatoirement et les place
     */
    private void makeAllTiles(){
        TileFactory factory = new TileFactory();
        ArrayList<Tile> tiles = new ArrayList<>();

        //on cree toutes les tuiles
        for (int i = 0; i < 20; i++)
            tiles.add(factory.createTileAngle());
        for (int i = 0; i < 12; i++)
            tiles.add(factory.createTileT());
        for (int i = 0; i < 18; i++)
            tiles.add(factory.createTileStraight());

        Collections.shuffle(tiles);  // Mélange des tuiles

        // remplissage du plateau
        placeTilesInBoard(tiles);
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
     * deplace les tuiles d'une colonne ou d'une ligne dans une direction
     * @param index l'index de la ligne ou colonne a faire coulisser (compris entre 0 et 6)
     * @param direction la direction Direction du mouvement
     */
    public void moveLine(int index, Direction direction) {
        //on prepare des parametres pour le deplacement
        int startX = 0, startY = 0, endX = 6, endY = 6;
        int increment = 1;
        switch (direction) {
            case LEFT -> { // On se déplace de gauche à droite
                startY = endY = index;
            }
            case RIGHT -> { // On se déplace de droite à gauche
                startX = 6;
                startY = endY = index;
                endX = 0;
                increment= -1;
            }
            case TOP -> { // On se déplace de haut en bas
                startX = endX = index;
                startY = 6;
                endY = 0;
                increment = -1;
            }
            case BOTTOM -> { // On se déplace de bas en haut
                startX = endX = index;
            }
        }

        Tile nextOut = _tiles[startX][startY]; //on fait sortir la tuile au bout de la ligne

        // on deplace chaque tuile dans la direction
        if (direction == Direction.LEFT || direction == Direction.RIGHT) {
            for (int i = startX ; i <= endX - increment ; i += increment) {
                _tiles[i][startY] = _tiles[i + increment][startY];
            }
        } else if (direction == Direction.TOP || direction == Direction.BOTTOM) {
            for (int i = startY ; i <= endY - increment ; i += increment) {
                _tiles[startX][i] = _tiles[startX][i + increment];
            }
        }
        //puis on ajoute a la fin la tuile qui etait dehors
        _tiles[endX][endY]=_outTile;
        _outTile = nextOut;
    }

    /**
     * Choisit une direction aléatoire pour une tuile
     */
    public static Direction getRandomDirection() {
        Random rand = new Random();

        ArrayList<Direction> validDirections = new ArrayList<>();
        Collections.addAll(validDirections, Direction.values());
        return validDirections.get(rand.nextInt(validDirections.size()));
    }

    /**
     * place une liste de toutes les tuiles dans l'ordre sur le plateau
     * @param tiles les 50 tile du jeu
     */
    public void placeTilesInBoard(ArrayList<Tile> tiles){
        if (tiles.size()>=50){
            for (int i = 0 ; i < 7 ; i++){
                for (int j = 0 ; j < 7 ; j++){
                    _tiles[i][j] = tiles.remove(0);
                }
            }
            _outTile = tiles.remove(0);
        }
    }

    /************************** Méthodes provisoires pour tester le plateau *********************/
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
    private String getTileSymbol(Tile tile) {
        // On récupère les entrées actives de la tuile
        boolean[] inputs = tile.getInputs();

        // Les caractères sont choisis en fonction des côtés connectés
        if (inputs[0] && inputs[1] && inputs[2] && !inputs[3]) return "┣";
        if (inputs[0] && inputs[1] && inputs[3] && !inputs[2]) return "┳";
        if (inputs[1] && inputs[2] && inputs[3] && !inputs[0]) return "┻";
        if (inputs[0] && inputs[2] && inputs[3] && !inputs[1]) return "┫";

        if (inputs[0] && inputs[1]) return "┗";
        if (inputs[1] && inputs[2]) return "┏";
        if (inputs[2] && inputs[3]) return "┓";
        if (inputs[3] && inputs[0]) return "┛";

        if (inputs[0] && inputs[2]) return "┃";
        if (inputs[1] && inputs[3]) return "━";

        return " ";
    }
}
