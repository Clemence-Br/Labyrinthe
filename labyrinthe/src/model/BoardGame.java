package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Collections;

public class BoardGame {
    public Tile[][] _tiles; // à mettre en private par la suite (juste pour tester dans le main)
    public Tile _outTile; // idem
    private ArrayList<int[]> _dispoCoord;

    public BoardGame(){
        _tiles = new Tile[7][7];
        _dispoCoord = new ArrayList<>();
        for (int i = 0 ; i < 7 ; i ++){
            for (int j = 0 ; j < 7 ; j++ ){
                int[] coord = new int[2];
                coord[0] = i;  // Coordonnée de ligne
                coord[1] = j;  // Coordonnée de colonne
                _dispoCoord.add(coord);
            }
        }
        Collections.shuffle(_dispoCoord);  // Mélange les éléments de la liste
        _outTile = null;
        makeAllTiles();
    }

    private void makeAllTiles(){
        TileFactory factory = new TileFactory();
        ArrayList<Tile> tiles = new ArrayList<>();
        int nbAngles = 20, nbT = 12, nbStraight = 18;

        //On determine le type de la tuile en trop
        Random random = new Random();
        int randInt = random.nextInt(3);
        Direction direction = BoardGame.getRandomDirection();
        switch (randInt) {
            case 0 -> {
                nbAngles--;
                tiles.add(factory.createTileAngle(new int[]{-1, -1}, direction));
            }
            case 1 -> {
                nbT--;
                tiles.add(factory.createTileT(new int[]{-1, -1}, direction));
            }
            case 2 -> {
                nbStraight--;
                tiles.add(factory.createTileStraight(new int[]{-1, -1}, direction));
            }
        }

        //on cree toutes les autres tuiles
        for (int i = 0; i < nbAngles; i++) {
            int[] coord = giveCoord();
            direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileAngle(coord, direction));
        }
        for (int i = 0; i < nbT; i++) {
            int[] coord = giveCoord();
            direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileT(coord, direction));
        }
        for (int i = 0; i < nbStraight; i++) {
            int[] coord = giveCoord();
            direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileStraight(coord, direction));
        }

        // remplit le plateau
        setTilesAt(tiles);
    }

    public int[] giveCoord(){ // public pour tester dans le main
        if (!_dispoCoord.isEmpty()){
            return _dispoCoord.remove(0);
        }
        return null;
    }

    public Tile getTileAt(int[] coord){
        int x = coord[0];
        int y = coord[1];
        return _tiles[x][y];
    }

    public void moveLine(int index, Direction direction) {
        int startX = 0, startY = 0;
        int endX = 6, endY = 6;
        int incrementX = 1, incrementY = 1;
        Tile nextOut; //La tuile qui va sortir du plateau
        // Définir les coordonnées de départ et d'arrivée en fonction de la direction
        switch (direction) {
            case RIGHT -> { // On se déplace de gauche à droite
                startY = index;
            }
            case LEFT -> { // On se déplace de droite à gauche
                startX = 6;
                startY = index;
                endX = 0;
                incrementX = -1;
            }
            case BOTTOM -> { // On se déplace de haut en bas
                startX = index;
                startY = 6;
                endY = 0;
                incrementY = -1;
            }
            case TOP -> { // On se déplace de bas en haut
                startX = index;
            }
        }

        nextOut = getTileAt(new int[]{startX, startY});

        // Déplacer chaque tuile dans la direction
        if (direction == Direction.LEFT || direction == Direction.RIGHT) {
            for (int i = startX; i <= endX; i += incrementX) { //On se deplace sur une ligne
                getTileAt(new int[]{i, startY}).move(direction);
            }
            _outTile.setCoord(new int[]{endX, index}); //Ajouter la tuile dehors
        } else if (direction == Direction.TOP || direction == Direction.BOTTOM) {
            for (int i = startY; i <= endY; i += incrementY) { //On se deplace sur une colonne
                getTileAt(new int[]{startX, i}).move(direction);
            }
            _outTile.setCoord(new int[]{index, endY}); //Ajouter la tuile dehors
        }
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

    public void setTilesAt(ArrayList<Tile> tiles){
        for(Tile tile : tiles){
            if (Arrays.equals(tile.getPosition(), new int[]{-1, -1})){
                _outTile = tile;
            }
            else{
                int y = tile.getPosition()[0];
                int x = tile.getPosition()[1];
                _tiles[x][y] = tile;
            }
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
