import controller.BoardGameController;
import model.BoardGame;
import model.Direction;
import model.Game;
import view.DisplayBoard;

public class Main {
    public static void main(String[] args) {

        Game game = new Game();
        BoardGameController controller = new BoardGameController(game);
        DisplayBoard display = new DisplayBoard(controller);
        display.initComponant(game.getBoardgame());

        game.getBoardgame().displayBoard();

        /*
        BoardGame board = new BoardGame();
        // Afficher le plateau
        board.displayBoard();

        board.moveLine(5, Direction.LEFT);

        board.displayBoard();*/
    }
}