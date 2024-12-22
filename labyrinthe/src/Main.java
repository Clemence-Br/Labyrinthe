import controller.GameController;
import model.Game;
import view.*;

public class Main {
    public static void main(String[] args) {

        Game game = new Game();
        GameController controller = new GameController(game);

        DisplayPlayers dp = new DisplayPlayers(controller);
        DisplayBoard db = new DisplayBoard(controller);
        DisplayControls dc = new DisplayControls(controller);
        DisplayGame dg = new DisplayGame(dp,db,dc);
        DisplayEnd de = new DisplayEnd(controller);

        game.addAllObservers(dc,db,dp,de);
    }
}