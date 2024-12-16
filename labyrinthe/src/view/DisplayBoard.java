package view;

import controller.BoardGameController;
import model.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DisplayBoard extends JFrame implements TileObserver, GameObserver, BoardObserver {
    private JPanel mainPanel;
    private JLabel[][] _tilesLabel;
    private ArrayList<JButton> _arrowBtn;
    private BoardGameController _controller;
    private ImageHelper _imgHelp;
    private DisplayPlayer _dp;
    private JLabel _outTileLabel;

    public DisplayBoard(BoardGameController controller, DisplayPlayer dp){
        super("Labyrinthe");
        setSize(1400, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Instanciation
        _controller = controller;
        _dp = dp;
        _tilesLabel = new JLabel[7][7];
        _arrowBtn = new ArrayList<>();
        mainPanel = new JPanel(new GridBagLayout());
        _imgHelp = new ImageHelper();
        _outTileLabel = new JLabel();

        //pack();
        setVisible(true);
    }

    /**
     * initilalisation des composants
     */
    @Override
    public void initComponant(BoardGame board) {
        // Panel qui englobe le jeu
        GridBagConstraints gbc = new GridBagConstraints();

        // Création de la grille 9*9
        JPanel grid = new JPanel(new GridLayout(9, 9, 2, 2));
        fillGrid(grid, board);

        // Tuile exterieure
        _outTileLabel.setIcon(imgFromTile(board.getOutTile()));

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

        // Configuration de out tile
        gbc.gridx = 0;                 // Colonne 0
        gbc.gridy = 3;                 // Ligne 3 (en dessous de `grid`)
        gbc.gridwidth = 1;             // Prend deux colonnes (2/3 de la largeur)
        gbc.gridheight = 1;            // Prend une ligne (1/4 de la hauteur)
        gbc.weightx = 2.0;             // Poids horizontal (2/3)
        gbc.weighty = 1.0;             // Poids vertical (1/4)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(_outTileLabel, gbc);

        // Configuration de Control Display
        gbc.gridx = 1;                 // Colonne 0
        gbc.gridy = 3;                 // Ligne 3 (en dessous de `grid`)
        gbc.gridwidth = 1;             // Prend deux colonnes (2/3 de la largeur)
        gbc.gridheight = 1;            // Prend une ligne (1/4 de la hauteur)
        gbc.weightx = 1.0;             // Poids horizontal (2/3)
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

        // Event
        arrowClick();

        setVisible(true);
    }

    /**
     * remplissage du tableau de jeu avec les boutons (9*9)
     */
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
                    _arrowBtn.add(btn);
                }
                else if (isCenter(i, j)) {
                    // Case de la grille 7x7 centrale
                    JLabel tile = new JLabel(imgFromTile(board.getTileAt(new int[] {j - 1, i - 1})));
                    tile.setHorizontalAlignment(SwingConstants.CENTER);
                    tile.setVerticalAlignment(SwingConstants.CENTER);

                    grid.add(tile);
                    _tilesLabel[i-1][j-1] = tile; // Ajout dans la liste de labels de tuiles
                }
                else{
                    grid.add(new JLabel()); // Label vide pour les espaces exterieurs
                }
            }
        }
    }

    /**
     * @param row ligne
     * @param col colonne
     * @return boolean de si nous somme dans la bordure (autour de la grille de 7*7)
     */
    private boolean isBorder(int row, int col) {
        // Bordures sans les coins
        boolean isBorder = (row == 0 || row == 8 || col == 0 || col == 8);
        boolean isCorner = (row == 0 && col == 0) || (row == 0 && col == 8) || (row == 8 && col == 0) || (row == 8 && col == 8);
        return isBorder && !isCorner;
    }

    /**
     * @param row ligne
     * @param col colonne
     * @return boolean de si nous somme dans le centre (grille de 7*7)
     */
    private boolean isCenter(int row, int col) {
        return row > 0 && row < 8 && col > 0 && col < 8;
    }

    /**
     * @param row ligne du bouton
     * @param col colonne du bouton
     * @return image de flèche
     */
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

    /**
     * @param tile tuile dont on a besoin l'image
     * @return image correspondant à une tuile en fonction de son type et sa direction
     */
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
     * mise en place d'un évènement pour appeler une méthode du controlleur
     * lorsqu'un bouton flèche est cliqué
     */
    private void arrowClick() {
        int index;
        Direction direction;
        for(JButton btn : _arrowBtn) {
            index = _arrowBtn.indexOf(btn);
            System.out.println(index);
            switch (index) {
                case 0,1,2 -> {
                    direction = Direction.TOP;
                    index = index * 2 + 1;
                }
                case 4,6,8 -> {
                    direction = Direction.RIGHT;
                    index = index - 3;
                }
                case 3,5,7 -> {
                    direction = Direction.LEFT;
                    index = index - 2;
                }
                default -> {
                    direction = Direction.BOTTOM;
                    index = index * 2 - 17;
                }
            }

            int finalIndex = index;
            Direction finalDirection = direction;
            btn.addActionListener(actionEvent  -> _controller.moveLine(finalIndex, finalDirection));
        }
    }

    /**
     * quand une tuile est deplacee, déplace toute sa ligne
     * @param index de la ligne ou la colonne bougée
     * @param direction vers laquelle les tuiles vont bouger
     */
    @Override
    public void reactToIsMoved(int index, Direction direction) {
        /*switch (direction) {
            case TOP -> { // On se déplace de haut en bas
                Icon out = _tilesLabel.get(48 - index).getIcon();
                for (int i = 0 ; i < 6 ; i++) { //on fait bouger toute la ligne
                    Icon icon = _tilesLabel.get(48 - index - (i + 1) * 7).getIcon();
                    _tilesLabel.get(48 - index - i * 7).setIcon(icon);
                }
                _tilesLabel.get(index).setIcon(_outTileLabel.getIcon());
                _outTileLabel.setIcon(out);
            }
            //vérifier right et left
            case RIGHT -> { // On se déplace de droite à gauche
                Icon out = _tilesLabel.get(index * 7 + 1).getIcon();
                for (int i = 0 ; i < 6 ; i++) { //on fait bouger toute la ligne
                    Icon icon = _tilesLabel.get(index * 7 + i + 1).getIcon();
                    _tilesLabel.get(index * 7 + i).setIcon(icon);
                }
                _tilesLabel.get(index * 7 + 7).setIcon(_outTileLabel.getIcon());
                _outTileLabel.setIcon(out);
            }
            case LEFT -> { // On se déplace de gauche à droite
                Icon out = _tilesLabel.get(index * 7 + 7).getIcon();
                for (int i = 6 ; i > 0 ; i--) { //on fait bouger toute la ligne
                    Icon icon = _tilesLabel.get(index * 7 + i - 1).getIcon();
                    _tilesLabel.get(index * 7 + i).setIcon(icon);
                }
                _tilesLabel.get(index * 7 + 1).setIcon(_outTileLabel.getIcon());
                _outTileLabel.setIcon(out);
            }
            case BOTTOM -> { // On se déplace de bas en haut
                Icon out = _tilesLabel.get(index).getIcon();
                for (int i = 0 ; i < 6 ; i++) { //on fait bouger toute la ligne
                    Icon icon = _tilesLabel.get(7 * (i + 1) + index + 1).getIcon();
                    _tilesLabel.get(7 * i + index + 1).setIcon(icon);
                }
                _tilesLabel.get(43 + index).setIcon(_outTileLabel.getIcon());
                _outTileLabel.setIcon(out);
            }
        }*/
        Icon nextOut = _outTileLabel.getIcon();
        switch (direction) {
            case TOP -> { // On se déplace de haut en bas
                //index = 6 - index; // inversion de l'index
                nextOut = _tilesLabel[6][index].getIcon();
                for (int i = 6 ; i > 0 ; i--) {
                    _tilesLabel[i][index].setIcon(_tilesLabel[i - 1][index].getIcon());
                }
                _tilesLabel[0][index].setIcon(_outTileLabel.getIcon());
            }
            case RIGHT -> { // On se déplace de droite à gauche
                //index = 6 - index; // inversion de l'index
                nextOut = _tilesLabel[index][0].getIcon();
                for (int i = 0 ; i < 6 ; i++) {
                    _tilesLabel[index][i].setIcon(_tilesLabel[index][i+1].getIcon());
                }
                _tilesLabel[index][6].setIcon(_outTileLabel.getIcon());
            }
            case BOTTOM -> { // On se déplace de bas en haut
                nextOut = _tilesLabel[0][index].getIcon();
                for (int i = 0 ; i < 6 ; i++) {
                    _tilesLabel[i][index].setIcon(_tilesLabel[i + 1][index].getIcon());
                }
                _tilesLabel[6][index].setIcon(_outTileLabel.getIcon());
            }
            case LEFT -> { // On se déplace de gauche à droite
                nextOut = _tilesLabel[index][6].getIcon();
                for (int i = 6 ; i > 0 ; i--) {
                    _tilesLabel[index][i].setIcon(_tilesLabel[index][i-1].getIcon());
                }
                _tilesLabel[index][0].setIcon(_outTileLabel.getIcon());
            }
        }
        _outTileLabel.setIcon(nextOut);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    @Override
    public void reactToRotate(Tile tile) {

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
