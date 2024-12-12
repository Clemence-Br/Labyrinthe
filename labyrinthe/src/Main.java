import controller.BoardGameController;
import model.Game;
import view.DisplayBoard;
import view.DisplayPlayer;

public class Main {
    public static void main(String[] args) {

        Game game = new Game();
        BoardGameController controller = new BoardGameController(game);
        DisplayPlayer dp = new DisplayPlayer(controller);
        DisplayBoard display = new DisplayBoard(controller, dp);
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