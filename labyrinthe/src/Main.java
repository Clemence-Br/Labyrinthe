import controller.GameController;
import model.Game;
import view.*;

public class Main {
    public static void main(String[] args) {

        //création d'un nouveau jeu
        Game game = new Game();
        GameController controller = new GameController(game);

        //création des vues
        DisplayPlayers dp = new DisplayPlayers(controller);
        DisplayBoard db = new DisplayBoard(controller);
        DisplayControls dc = new DisplayControls(controller);
        DisplayGame dg = new DisplayGame(dp,db,dc);
        DisplayEnd de = new DisplayEnd(controller);

        //ajout des observeurs
        game.addAllObservers(dc,db,dp,de);
    }
}