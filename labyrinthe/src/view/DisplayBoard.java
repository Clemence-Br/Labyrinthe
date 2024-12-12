package view;

import controller.BoardGameController;
import model.BoardGame;
import model.GameObserver;
import model.TileObserver;
import model.Type;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DisplayBoard extends JFrame implements TileObserver, GameObserver {
    private JPanel mainPanel;
    private ArrayList<JLabel> _tilesLabel;
    private BoardGameController _controller;
    private ImageHelper _imgHelp;

    public DisplayBoard(BoardGameController controller){
        super("Labyrinthe");
        setSize(1500, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Instanciation
        _controller = controller;
        _tilesLabel = new ArrayList<>();
        mainPanel = new JPanel(new GridBagLayout());
        _imgHelp = new ImageHelper();

        //pack();
        setVisible(true);
    }

    @Override
    public void initComponant(BoardGame board) {
        // Panel qui englobe le jeu
        GridBagConstraints gbc = new GridBagConstraints();

        // Création de la grille 9*9
        JPanel grid = new JPanel(new GridLayout(9, 9, 2, 2));
        fillGrid(grid, board);

        // Joueurs
        JLabel player1 = new JLabel("Joueur 1", SwingConstants.CENTER);
        JLabel player2 = new JLabel("Joueur 2", SwingConstants.CENTER);
        JLabel player3 = new JLabel("Joueur 3", SwingConstants.CENTER);
        JLabel player4 = new JLabel("Joueur 4", SwingConstants.CENTER);

        // Panel de controle (tuile supplémentaire + rotation tuile + touches déplacement)
        JPanel controlDisplay = new JPanel(new GridLayout(3,3));
        JLabel controlLabel = new JLabel("Display de contrôle", SwingConstants.CENTER);

        // Positionnement des composants
        // Position de la grille (gauche)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.6;
        gbc.weighty = 1;
        mainPanel.add(grid, gbc);

        // Position du label joueur 1 (haut droite)
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        mainPanel.add(player1, gbc);

        // Position du label joueur 2 (haut droite)
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        mainPanel.add(player2, gbc);

        // Position du label joueur 3 (bas droite)
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        mainPanel.add(player3, gbc);

        // Position du label joueur 4 (bas droite)
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        mainPanel.add(player4, gbc);

        // Position du panel de contrôle (bas)
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        mainPanel.add(controlDisplay, gbc);

        // Position du label de contrôle
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        controlDisplay.add(controlLabel, gbc);

        setContentPane(mainPanel);
        setVisible(true);
    }

    private void fillGrid(JPanel grid, BoardGame board) {
        // Ajout des composants à la grille 9*9
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (isBorder(i, j) && (i + j) % 2 == 0) {
                    JButton btn = new JButton();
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

    // Image correspondant à la tuile donnée
    private ImageIcon imgFromTile(model.Tile tile) {
        ImageIcon icon;
        Image image;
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

        icon = new ImageIcon(path);
        image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        if (image == null) return null;

        return new ImageIcon(image);
    }

    /**
     * quand une tuile est deplacee
     * @param coord un int[2] representant les coordonnées (x,y) de la destination
     */
    @Override
    public void reactToIsMoved(int[] coord) {

    }

    @Override
    public void reactToRotate() {

    }

    /**
     * quand le joueur se deplace
     * @param coord un int[2] representant les coordonnées (x,y) de la destination
     */
    @Override
    public void reactToMove(int[] coord) {

    }

    @Override
    public void reactToNextGoal() {

    }

    @Override
    public void reactToNextPlayerTurn() {

    }
}
