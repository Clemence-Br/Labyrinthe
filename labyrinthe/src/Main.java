import model.BoardGame;
import model.Direction;

public class Main {
    public static void main(String[] args) {

        BoardGame board = new BoardGame();

        // Afficher le plateau
        board.displayBoard();

        board.moveLine(6, Direction.RIGHT);

        board.displayBoard();
    }
}