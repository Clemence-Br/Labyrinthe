import controller.BoardGameController;
import model.BoardGame;
import model.Direction;
import model.Game;
import view.DisplayBoard;
import view.DisplayPlayer;

public class Main {
    public static void main(String[] args) {

        Game game = new Game();
        BoardGameController controller = new BoardGameController(game);
        BoardGame board = new BoardGame();
        DisplayPlayer dp = new DisplayPlayer(new BoardGameController(game));
        DisplayBoard display = new DisplayBoard(controller, dp);
        display.initComponant(game.getBoardgame());

        // Afficher le plateau
        board.displayBoard();

        //board.moveLine(5, Direction.LEFT);

       // board.displayBoard();
    }
}