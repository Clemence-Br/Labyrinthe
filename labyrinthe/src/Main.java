import model.BoardGame;
import model.Direction;
import view.DisplayBoard;

public class Main {
    public static void main(String[] args) {

        BoardGame board = new BoardGame();
        DisplayBoard display = new DisplayBoard(board);

        // Afficher le plateau
        board.displayBoard();

        board.moveLine(5, Direction.LEFT);

        board.displayBoard();
    }
}