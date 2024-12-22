package view;

import controller.GameController;
import model.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class DisplayBoard extends JFrame implements PlayerObserver, BoardObserver, TileObserver {
    private final JPanel mainPanel;
    private final JLabel[][] _tilesLabel;
    private final ArrayList<JButton> _arrowBtn;
    private static GameController _controller;
    private final JLabel _outTileLabel;

    public DisplayBoard(GameController controller){
        // Instanciation
        _controller = controller;
        _tilesLabel = new JLabel[7][7];
        _arrowBtn = new ArrayList<>();
        mainPanel = new JPanel(new GridBagLayout());
        _outTileLabel = new JLabel();
        JButton _rotate = new JButton("rotate");

        // Création de la grille 9*9
        JPanel grid = new JPanel(new GridLayout(9, 9, 2, 2));
        fillGrid(grid);

        //ajout des joueurs sur le plateau
        placePlayersOnStart();

        // Event
        arrowClick();
        _rotate.addActionListener(actionEvent -> _controller.rotate());

        // Panel de la outTile et bouton rotate
        JPanel outPanel = new JPanel();
        outPanel.setLayout(new BoxLayout(outPanel, BoxLayout.Y_AXIS));
        _rotate.setAlignmentX(Component.CENTER_ALIGNMENT); // alignement
        _outTileLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        outPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 30, 10)); // Espace autour du panel
        outPanel.add(_rotate);
        outPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Espace vertical de 10 pixels
        outPanel.add(_outTileLabel);

        // Positionnement des composants
        GridBagConstraints gbc = new GridBagConstraints();

        // grid : à gauche
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.6; // Donne plus de poids à grid
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH; // Remplit toute la cellule
        mainPanel.add(grid, gbc);

// panelOut : en haut à droite
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.4; // Moins d'importance pour le panelOut
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL; // Étire horizontalement
        gbc.anchor = GridBagConstraints.SOUTH; // Positionne vers le haut
        mainPanel.add(outPanel, gbc);

    }

    /**
     * @return le panel principal qui contient tous les composants
     */
    public JPanel getMainPanel(){
        pack();
        return mainPanel;
    }

    /**
     * remplissage du tableau de jeu avec les boutons (9*9)
     */
    private void fillGrid(JPanel grid) {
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
                    Tile tile = _controller.getTileAt(new int[] {j - 1, i - 1});
                    JLabel tileLabel = new JLabel(imgFromTile(tile.getType(), tile.getOrientation(), tile.getGoal()));
                    tileLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    tileLabel.setVerticalAlignment(SwingConstants.CENTER);

                    grid.add(tileLabel);
                    _tilesLabel[i-1][j-1] = tileLabel; // Ajout dans la liste de labels de tuiles
                }
                else{
                    grid.add(new JLabel()); // Label vide pour les espaces exterieurs
                }
            }
        }
        Tile tile = _controller.getOutTile();
        _outTileLabel.setIcon(imgFromTile(tile.getType(), tile.getOrientation(), tile.getGoal()));
    }

    private void placePlayersOnStart(){
        //placement du joueur bleu (top left)
        String bluePawnPath = "img/imgPawn/blue.png";
        BufferedImage backgroundImg = iconToImage(_tilesLabel[0][0].getIcon());
        Image image = mergeImage(backgroundImg,bluePawnPath);
        image = image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        _tilesLabel[0][0].setIcon(new ImageIcon(image));

        //placement du joueur vert (top right)
        String greenPawnPath = "img/imgPawn/green.png";
        backgroundImg = iconToImage(_tilesLabel[0][6].getIcon());
        image = mergeImage(backgroundImg,greenPawnPath);
        image = image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        _tilesLabel[0][6].setIcon(new ImageIcon(image));

        //placement du joueur jaune (down left)
        String yellowPawnPath = "img/imgPawn/yellow.png";
        backgroundImg = iconToImage(_tilesLabel[6][0].getIcon());
        image = mergeImage(backgroundImg,yellowPawnPath);
        image = image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        _tilesLabel[6][0].setIcon(new ImageIcon(image));

        //placement du joueur rouge (down right)
        String redPawnPath = "img/imgPawn/red.png";
        backgroundImg = iconToImage(_tilesLabel[6][6].getIcon());
        image = mergeImage(backgroundImg,redPawnPath);
        image = image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        _tilesLabel[6][6].setIcon(new ImageIcon(image));

        repaint();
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
            path = "img/imgPaths/arrow_right.png";
        if (col == 8)
            path = "img/imgPaths/arrow_left.png";
        if (row == 0)
            path = "img/imgPaths/arrow_bottom.png";
        if (row == 8)
            path = "img/imgPaths/arrow_top.png";
        ImageIcon icon = new ImageIcon(path);
        Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        if (image == null) return null;

        return new ImageIcon(image);
    }

    /**
     * @param type de la tuile
     * @param direction de la tuile
     * @return image correspondant à une tuile en fonction de son type et sa direction
     */
    static ImageIcon imgFromTile(model.Type type, Direction direction, Goal goal) {
        String path = null;
        if (type == model.Type.STRAIGHT)
            path = switch (direction) {
                case TOP, BOTTOM -> "img/imgPaths/line_top.png";
                case RIGHT,LEFT -> "img/imgPaths/line_right.png";
            };

        if (type == model.Type.ANGLE)
            path = switch (direction) {
                case TOP -> "img/imgPaths/angle_top.png";
                case RIGHT -> "img/imgPaths/angle_right.png";
                case BOTTOM -> "img/imgPaths/angle_bottom.png";
                case LEFT -> "img/imgPaths/angle_left.png";
            };

        if (type == model.Type.T)
            path = switch (direction) {
                case TOP -> "img/imgPaths/T_top.png";
                case RIGHT -> "img/imgPaths/T_right.png";
                case BOTTOM -> "img/imgPaths/T_bottom.png";
                case LEFT -> "img/imgPaths/T_left.png";
            };
        Image image = null;
        if ( goal != null){ //Si un goal se trouve sur cette tuile
            String goalPath = "img/imgGoals/" + goal.toString().toLowerCase() + ".png"; //on recupere son image
            try{
                image = merge(path, goalPath); //on la merge avec l'image actuelle de la tuile
                image = image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);

            }
            catch (Exception e){
                System.err.println("Une erreur est survenue lors de la fusion des images : " + e.getMessage());
            }
        }
        else {
            ImageIcon icon = new ImageIcon(path);
            image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        }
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
     *  Generate a new image from a background image and a foreground image
     *
     * @param backgroundPath is the path of the background image
     * @param foregroundPaths is the list of path of the other images
     * @return an image combining the foreground image over the background image
     */
    public static BufferedImage merge(String backgroundPath, String... foregroundPaths ) throws IOException {
        BufferedImage image1 = ImageIO.read(new File(backgroundPath));
        BufferedImage mergedImage = new BufferedImage( image1.getWidth(), image1.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = mergedImage.createGraphics();
        g2d.drawImage(image1, 0, 0, null);
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER));
        for ( String path : foregroundPaths ) {
            BufferedImage image2 = ImageIO.read(new File(path));
            g2d.drawImage(image2, 0, 0, null);
        }
        g2d.dispose();
        return mergedImage;
    }

    /**
     *  Generate a new image from a background image and a foreground image
     *
     * @param baseImage is the background image
     * @param mergeImagePath is the list of path of the other images
     * @return an image combining the foreground image over the background image
     */
    public static BufferedImage mergeImage(BufferedImage baseImage, String mergeImagePath){
        BufferedImage mergedImage = new BufferedImage(baseImage.getWidth(), baseImage.getHeight(), BufferedImage.TYPE_INT_ARGB);
        BufferedImage mergeImage = null;
        try {mergeImage = ImageIO.read(new File(mergeImagePath));}
        catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
        Graphics2D g = mergedImage.createGraphics();
        g.drawImage(baseImage, 0, 0, null);
        g.drawImage(mergeImage, 0, 0, null);
        g.dispose();
        return mergedImage;
    }

    /**
     * Convertit une Icon en BufferedImage
     *
     * @param icon L'Icon à convertir
     * @return L'image convertie en BufferedImage
     */
    public static BufferedImage iconToImage(Icon icon) {
        if (icon == null) {
            throw new IllegalArgumentException("L'icône ne peut pas être null");
        }
        BufferedImage image = new BufferedImage(icon.getIconWidth(), icon.getIconHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        icon.paintIcon(null, g2d, 0, 0);
        g2d.dispose();

        return image;
    }

    /**
     * quand une tuile est deplacee, déplace toute sa ligne
     * @param index de la ligne ou la colonne bougée
     * @param direction vers laquelle les tuiles vont bouger
     */
    @Override
    public void reactToIsMoved(int index, Direction direction) {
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

    /**
     * rafraichit l'image de la tuile qui est tournée
     * @param type son type
     * @param direction la direction dans laquelle elle est orientee
     * @param goal l'objectif se trouvant sur cette tuile
     */
    @Override
    public void reactToRotate(model.Type type, Direction direction, Goal goal) {
        _outTileLabel.setIcon(imgFromTile(type, direction, goal));
        repaint();
    }

    /**
     * quand le joueur se deplace
     * @param coord un int[2] representant les coordonnées (x,y) de la destination
     */
    @Override
    public void reactToMove(int[] lastcoord, int[] coord, int id) {
        //On ajoute le personnage a sa nouvelle position
        String pawnPath = switch (id) {
            case 1 -> "img/imgPawn/blue.png";
            case 2 -> "img/imgPawn/green.png";
            case 3 -> "img/imgPawn/yellow.png";
            default -> "img/imgPawn/red.png";
        };
        BufferedImage backgroundImg = iconToImage(_tilesLabel[coord[0]][coord[1]].getIcon());
        Image image = mergeImage(backgroundImg,pawnPath);
        image = image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        _tilesLabel[coord[0]][coord[1]].setIcon(new ImageIcon(image));

        //On regenere la tuile ou il etait avant si c'etait la out tile
        if ((lastcoord[0] + coord[0] == 6) || (lastcoord[1]+coord[1] == 6) ){
            Tile tile = _controller.getBoardGame().getOutTile();
            _outTileLabel.setIcon(imgFromTile(_controller.getType(tile), _controller.getDirection(tile), _controller.getGoal(tile)));
        }
    }

    @Override
    public void reactToNextGoal(Goal newGoal, int nbGoalsLeft, int nbGoalsDone) {
        //Rien à faire
    }

    /**
     *  si un joueur gagne on retire le plateau pour que le jeu s'arrete
     * @param id le numéro identifiant le joueur
     */
    @Override
    public void reactToWin(int id) {
        mainPanel.removeAll(); // Supprime tous les composants
        mainPanel.revalidate(); // Réorganise le layout
        mainPanel.repaint(); //Redessine le panel
    }
}
