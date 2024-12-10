package view;


import model.BoardGame;
import model.PlayerObserver;
import model.TileObserver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class DisplayBoard extends JFrame implements TileObserver, PlayerObserver {
    private JPanel mainPanel;
    private BoardGame _board;

    public DisplayBoard(BoardGame board){
        super("Labyrinthe");
        setSize(1500, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        _board = board;

        addComponants();





        setContentPane(mainPanel);
        setVisible(true);
    }

    private void addComponants(){
        // Panel qui englobe le jeu
        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH; // BOTH = les composants remplissent l'espace

        // Création de la grille 9*9
        JPanel grid = new JPanel(new GridLayout(9, 9));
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
        gbc.weighty = 1;
        mainPanel.add(player1, gbc);

        // Position du label joueur 2 (haut droite)
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        gbc.weighty = 1;
        mainPanel.add(player2, gbc);

        // Position du label joueur 3 (bas droite)
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        gbc.weighty = 1;
        mainPanel.add(player3, gbc);

        // Position du label joueur 4 (bas droite)
        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        gbc.weighty = 1;
        mainPanel.add(player4, gbc);

        // Position du panel de contrôle (bas)
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        gbc.weighty = 1;
        mainPanel.add(controlDisplay, gbc);

        // Position du label de contrôle
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        controlDisplay.add(controlLabel, gbc);
    }

    private void fillGrid(JPanel grid){
        // Ajout des composants à la grille 9*9
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (isBorder(i, j) && (i + j) % 2 == 0) {
                    JButton btn = new JButton();
                    grid.add(btn);
                }
                else if (isCenter(i, j)) {
                    // Case de la grille 7x7 centrale
                    //JLabel tile = new JLabel((i - 1) + "-" + (j - 1));
                    ImageIcon icon = imgFromTile(_board.getTileAt(new int[] {i - 1, j - 1}).getType());
                    JLabel tile = createTileLabel(icon);
                    grid.add(tile);
                }
                else{
                    grid.add(new JLabel()); // Label vide pour les espaces exterieurs
                }
            }
        }
    }

    private JLabel createTileLabel(ImageIcon icon) {
        JLabel label = new JLabel();
        label.setSize(1,1);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);

        // Listener pour ajuster l'image à la taille du conteneur
        // Lorsque le JLabel est redimensionné, la méthode componentResized est appelée
        label.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                // Redimensionne l'image à la taille actuelle du label
                if (icon != null) {
                    Image img = icon.getImage();
                    Image resizedImage = img.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(resizedImage));
                }
            }
        });

        return label;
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
    private ImageIcon imgFromTile(model.Type tile) {
        switch (tile) {
            case STRAIGHT -> {
                return new ImageIcon("img/tuile_line.png");
            }
            case ANGLE -> {
                return new ImageIcon("img/tuile_angle.png");
            }
            case T -> {
                return new ImageIcon("img/tuile_T.png");
            }
        }
        return null;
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
