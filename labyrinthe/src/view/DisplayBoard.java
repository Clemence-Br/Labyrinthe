package view;


import model.BoardGame;
import model.PlayerObserver;
import model.TileObserver;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class DisplayBoard extends JFrame implements TileObserver, PlayerObserver {
    private JPanel mainPanel;
    private BoardGame _board;
    private ArrayList<JLabel> tilesLabel;

    public DisplayBoard(BoardGame board){
        super("Labyrinthe");
        setSize(1500, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Instanciation
        tilesLabel = new ArrayList<>();
        _board = board;

        addComponants();

        setContentPane(mainPanel);
        //pack();
        setVisible(true);
    }

    private void addComponants() {
        // Panel qui englobe le jeu
        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Création de la grille 9*9
        JPanel grid = new JPanel(new GridLayout(9, 9, 2, 2));
        fillGrid(grid);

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
    }

    private void fillGrid(JPanel grid) {
        // Ajout des composants à la grille 9*9
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (isBorder(i, j) && (i + j) % 2 == 0) {
                    JButton btn = new JButton();
                    grid.add(btn);
                }
                else if (isCenter(i, j)) {
                    // Case de la grille 7x7 centrale
                    JLabel tile = new JLabel(imgFromTile(_board.getTileAt(new int[] {i - 1, j - 1})));
                    tile.setHorizontalAlignment(SwingConstants.CENTER);
                    tile.setVerticalAlignment(SwingConstants.CENTER);

                    grid.add(tile);
                    tilesLabel.add(tile); // Ajout dans la liste de labels de tuiles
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
        switch (tile.getType()) {
            case STRAIGHT -> icon = new ImageIcon("img/tuile_line.png");
            case ANGLE -> icon = new ImageIcon("img/tuile_angle.png");
            case T -> icon = new ImageIcon("img/tuile_T.png");
            default -> throw new IllegalArgumentException("Type de tuile inconnu");
        }
        image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        if (image == null) {
            return null;
        }

        // rotation (ne marche pas pour le moment
        /*
        BufferedImage buff = new BufferedImage(100,100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = buff.createGraphics();
        g2d.drawImage(image, 0, 0, null);
        g2d.dispose();

        switch (tile.getOrientation()) {
            case RIGHT -> buff = rotateClockwise(buff);
            case BOTTOM -> {
                buff = rotateClockwise(buff);
                buff = rotateClockwise(buff);
            }
            case LEFT -> {
                buff = rotateClockwise(buff);
                buff = rotateClockwise(buff);
                buff = rotateClockwise(buff);
            }
        }

        return new ImageIcon(buff); */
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
}
