import controller.BoardGameController;
import model.Game;
import view.*;

public class Main {
    public static void main(String[] args) {

        Game game = new Game();
        BoardGameController controller = new BoardGameController(game);
        DisplayPlayers dp = new DisplayPlayers(controller);
        DisplayBoard db = new DisplayBoard(controller);
        db.initComponant(game.getBoardgame());
        DisplayControls dc = new DisplayControls(controller);
        DisplayGame dg = new DisplayGame(controller,dp,db,dc);
        DisplayEnd de = new DisplayEnd(controller);
        game.addAllObservers(dc,db,dp,de);
        game.getBoardgame().displayBoard();

        /*
        BoardGame board = new BoardGame();
        // Afficher le plateau
        board.displayBoard();

        board.moveLine(5, Direction.LEFT);

        board.displayBoard();*/
    }
}