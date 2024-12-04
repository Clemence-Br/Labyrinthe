package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BoardGame {
    private Tile[][] _tiles; // à mettre en public pour le test d'affichage console du main
    private Tile _outTile;

    public BoardGame(){
        _tiles = new Tile[7][7];
    }

    int[] giveCoord(Tile tile){
        return null;
    }

    public Tile getTileAt(int[] coord){
        int x = coord[0];
        int y = coord[1];
        return _tiles[x][y];
    }

    public void moveLine(int index, Direction direction) {

    }

    /**
     * Génère des coordonnées aléatoires (non occupées) pour une tuile
     */
    public int[] getRandomCoord() {
        Random rand = new Random();
        int[] coord;
        boolean isOccupied;

        do {
            coord = new int[]{rand.nextInt(7), rand.nextInt(7)};
            isOccupied = _tiles[coord[0]][coord[1]] != null; // Vérifie si la case est occupée
        } while (isOccupied);
        return coord;
    }

    /**
     * Choisit une direction aléatoire pour une tuile
     */
    public static Direction getRandomDirection() {
        Random rand = new Random();
        Direction[] directions = Direction.values();

        // Exclusion du NONE de l'enum
        List<Direction> validDirections = new ArrayList<>();
        for (Direction direction : directions) {
            if (direction != Direction.NONE) {
                validDirections.add(direction);
            }
        }
        return validDirections.get(rand.nextInt(validDirections.size()));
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
