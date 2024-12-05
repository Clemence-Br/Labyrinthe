import model.BoardGame;
import model.Direction;
import model.Tile;
import model.TileFactory;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        TileFactory factory = new TileFactory();
        BoardGame board = new BoardGame();

        // Listes de tuiles
        ArrayList<Tile> tiles = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            int[] coord = board.giveCoord();
            Direction direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileAngle(coord, direction));
        }
        for (int i = 0; i < 12; i++) {
            int[] coord = board.giveCoord();
            Direction direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileT(coord, direction));
        }
        for (int i = 0; i < 17; i++) {
            int[] coord = board.giveCoord();
            Direction direction = BoardGame.getRandomDirection();
            tiles.add(factory.createTileStraight(coord, direction));
        }

        // Remplir le plateau
        board.setTilesAt(tiles);

        // Afficher le plateau
        System.out.println("Affichage du plateau :");
        board.displayBoard();
    }
}