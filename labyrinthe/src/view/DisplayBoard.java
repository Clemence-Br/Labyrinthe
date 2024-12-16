package view;

import controller.BoardGameController;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DisplayBoard extends JFrame implements GameObserver, PlayerObserver {
    private JPanel mainPanel;
    private ArrayList<JLabel> _tilesLabel;
    private BoardGameController _controller;
    private ImageHelper _imgHelp;

    public DisplayBoard(BoardGameController controller){
        // Instanciation
        _controller = controller;
        _tilesLabel = new ArrayList<>();
        mainPanel = new JPanel(new GridBagLayout());
        _imgHelp = new ImageHelper();

        //pack();
    }

    public JPanel getMainPanel(){
        pack();
        return mainPanel;
    }

    @Override
    public void reactToNextPlayerTurn(Player nextPlayer, Tile outTile) {

    }

    @Override
    public void initComponant(BoardGame board) {
        // Panel qui englobe le jeu
        GridBagConstraints gbc = new GridBagConstraints();

        // Création de la grille 9*9
        JPanel grid = new JPanel(new GridLayout(9, 9, 2, 2));
        fillGrid(grid, board);

        mainPanel = grid;
    }

    private void fillGrid(JPanel grid, BoardGame board) {
        // Ajout des composants à la grille 9*9
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (isBorder(i, j) && (i + j) % 2 == 0) {
                    JButton btn = new JButton();
                    btn.setOpaque(false); // transparent
                    btn.setContentAreaFilled(false); // zone de contenu
                    btn.setBorderPainted(false); // bordure

                    btn.setIcon(arrowImg(i, j));
                    grid.add(btn);
                }
                else if (isCenter(i, j)) {
                    // Case de la grille 7x7 centrale
                    JLabel tile = new JLabel(imgFromTile(board.getTileAt(new int[] {j - 1, i - 1})));
                    tile.setHorizontalAlignment(SwingConstants.CENTER);
                    tile.setVerticalAlignment(SwingConstants.CENTER);

                    grid.add(tile);
                    _tilesLabel.add(tile); // Ajout dans la liste de labels de tuiles
                }
                else{
                    grid.add(new JLabel()); // Label vide pour les espaces exterieurs
                }
            }
        }
    }

    // Vérifier si une case est sur la bordure
    private boolean isBorder(int row, int col) {
        // Bordures sans les coins
        boolean isBorder = (row == 0 || row == 8 || col == 0 || col == 8);
        boolean isCorner = (row == 0 && col == 0) || (row == 0 && col == 8) || (row == 8 && col == 0) || (row == 8 && col == 8);
        return isBorder && !isCorner;
    }

    // Vérifier si une case est au centre (grille 7x7)
    private boolean isCenter(int row, int col) {
        return row > 0 && row < 8 && col > 0 && col < 8;
    }

    private ImageIcon arrowImg(int row, int col) {
        String path = null;
        if (col == 0)
            path = "img/arrow_right.png";
        if (col == 8)
            path = "img/arrow_left.png";
        if (row == 0)
            path = "img/arrow_bottom.png";
        if (row == 8)
            path = "img/arrow_top.png";
        ImageIcon icon = new ImageIcon(path);
        Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        if (image == null) return null;

        return new ImageIcon(image);
    }

    // Image correspondant à la tuile donnée
    private ImageIcon imgFromTile(model.Tile tile) {
        String path = null;
        if (tile.getType() == model.Type.STRAIGHT)
            path =  switch (tile.getOrientation()) {
                case TOP, BOTTOM -> "img/line_top.png";
                case RIGHT,LEFT -> "img/line_right.png";
            };

        if (tile.getType() == model.Type.ANGLE)
            path = switch (tile.getOrientation()) {
                case TOP -> "img/angle_top.png";
                case RIGHT -> "img/angle_right.png";
                case BOTTOM -> "img/angle_bottom.png";
                case LEFT -> "img/angle_left.png";
            };

        if (tile.getType() == model.Type.T)
            path = switch (tile.getOrientation()) {
                case TOP -> "img/T_top.png";
                case RIGHT -> "img/T_right.png";
                case BOTTOM -> "img/T_bottom.png";
                case LEFT -> "img/T_left.png";
            };

        ImageIcon icon = new ImageIcon(path);
        Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        if (image == null) return null;

        return new ImageIcon(image);
    }

    @Override
    public void reactToMove(int[] coord) {
        //A supp avec initComponant
    }

    @Override
    public void reactToNextGoal(Goal newGoal, int nbGoalsLeft, int nbGoalsDone) {
        //Rien à faire
    }

    @Override
    public void reactToWin() {
        mainPanel.removeAll(); // Supprime tous les composants
        mainPanel.revalidate(); // Réorganise le layout
        mainPanel.repaint(); //Redessine le panel
    }
}
