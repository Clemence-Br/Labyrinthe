import model.BoardGame;

public class Main {
    public static void main(String[] args) {

        BoardGame board = new BoardGame();

        // Afficher le plateau
        System.out.println("Affichage du plateau :");
        board.displayBoard();
    }
}