package view;

import controller.BoardGameController;
import model.BoardGame;
import model.GameObserver;
import model.TileObserver;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DisplayBoard extends JFrame implements TileObserver, GameObserver {
    private JPanel mainPanel;
    private ArrayList<JLabel> _tilesLabel;
    private BoardGameController _controller;
    private ImageHelper _imgHelp;
    private DisplayPlayer _dp;


    public DisplayBoard(BoardGameController controller, DisplayPlayer dp){
        super("Labyrinthe");
        setSize(1400, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Instanciation
        _controller = controller;
        _dp = dp;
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

        // Panel de controle (tuile supplémentaire + rotation tuile + touches déplacement)
        JPanel controlDisplay = new JPanel(new GridLayout(3,3));
        JLabel controlLabel = new JLabel("Display de contrôle", SwingConstants.CENTER);

        // Positionnement des composants
        // Position de la grille (gauche)
        gbc.gridx = 0;                 // Colonne 0
        gbc.gridy = 0;                 // Ligne 0
        gbc.gridwidth = 2;             // Prend deux colonnes (2/3 de la largeur)
        gbc.gridheight = 3;            // Prend trois lignes (3/4 de la hauteur)
        gbc.weightx = 2.0;             // Poids horizontal (2/3)
        gbc.weighty = 3.0;             // Poids vertical (3/4)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(grid, gbc);

        // Configuration de Control Display
        gbc.gridx = 0;                 // Colonne 0
        gbc.gridy = 3;                 // Ligne 3 (en dessous de `grid`)
        gbc.gridwidth = 2;             // Prend deux colonnes (2/3 de la largeur)
        gbc.gridheight = 1;            // Prend une ligne (1/4 de la hauteur)
        gbc.weightx = 2.0;             // Poids horizontal (2/3)
        gbc.weighty = 1.0;             // Poids vertical (1/4)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(controlDisplay, gbc);

        // Configuration de _dp.mainPanel
        gbc.gridx = 2;                 // Colonne 2 (tiers droit)
        gbc.gridy = 0;                 // Ligne 0
        gbc.gridwidth = 1;             // Prend une colonne (1/3 de la largeur)
        gbc.gridheight = 4;            // Prend toutes les lignes (4/4 de la hauteur)
        gbc.weightx = 1.0;             // Poids horizontal (1/3)
        gbc.weighty = 4.0;             // Poids vertical (toute la hauteur)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(_dp.mainPanel, gbc);


        // Position du label de contrôle
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        controlDisplay.add(controlLabel, gbc);

        mainPanel.revalidate();
        mainPanel.repaint();

        setContentPane(mainPanel);
        setVisible(true);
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
