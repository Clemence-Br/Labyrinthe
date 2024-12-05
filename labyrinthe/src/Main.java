import model.BoardGame;
import model.Direction;
import model.Tile;
import model.TileFactory;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        TileFactory factory = new TileFactory();
        BoardGame board = new BoardGame();

        // Listes de tuiles
        ArrayList<Tile> tiles = new ArrayList<>();
        int nbAngles = 20, nbT = 12, nbStraight = 18;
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

        for (int i = 0; i < nbAngles; i++) {
            int[] coord = board.giveCoord();
            direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileAngle(coord, direction));
        }
        for (int i = 0; i < nbT; i++) {
            int[] coord = board.giveCoord();
            direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileT(coord, direction));
        }
        for (int i = 0; i < nbStraight; i++) {
            int[] coord = board.giveCoord();
            direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileStraight(coord, direction));
        }

        // Remplir le plateau
        board.setTilesAt(tiles);

        // Afficher le plateau
        System.out.println("Affichage du plateau :");
        board.displayBoard();
    }
}