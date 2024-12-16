import controller.BoardGameController;
import model.Direction;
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

        game.getBoardgame().addGameObserver(display);
        game.getBoardgame().displayBoard();
        // Test terminal
        /*
        game.getBoardgame().displayBoard();
        game.getBoardgame().moveLine(1,Direction.LEFT);
        game.getBoardgame().displayBoard();
         */
    }
}