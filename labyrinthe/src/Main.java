import model.BoardGame;
import model.Direction;
import model.Tile;
import model.TileFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TileFactory factory = new TileFactory();
        BoardGame board = new BoardGame();

        // Listes de tuiles
        List<Tile> tiles = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            int[] coord = board.giveCoord();
            Direction direction = board.getRandomDirection();
            tiles.add(factory.createTileAngle(coord, direction));
        }
        for (int i = 0; i < 12; i++) {
            int[] coord = board.giveCoord();
            Direction direction = board.getRandomDirection();
            tiles.add(factory.createTileT(coord, direction));
        }
        for (int i = 0; i < 17; i++) {
            int[] coord = board.giveCoord();
            Direction direction = board.getRandomDirection();
            tiles.add(factory.createTileStraight(coord, direction));
        }

        // Mélanger les tuiles
        Collections.shuffle(tiles);

        // Remplir le plateau
        int tileIndex = 0;
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (tileIndex < tiles.size()) {
                    board._tiles[x][y] = tiles.get(tileIndex++);
                } else {
                    board._tiles[x][y] = null; // Par précaution
                }
            }
        }
        board._outTile = tiles.get(42);

        // Afficher le plateau
        System.out.println("Affichage du plateau :");
        board.displayBoard();
    }
}