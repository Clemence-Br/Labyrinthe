package view;

import controller.BoardGameController;
import model.*;

import javax.swing.*;
import java.awt.*;

public class DisplayControls extends JFrame implements GameObserver, TileObserver {
    private JPanel _mainPanel;
    private JLabel currentPlayer, outTile;
    BoardGameController _controller;
    public DisplayControls(BoardGameController controller, BoardGame board){
        _controller = controller;

        //Initialisation des composants
        // Panel de controle (tuile supplémentaire + rotation tuile + touches déplacement)
        _mainPanel = new JPanel(new GridBagLayout());

        outTile = new JLabel("Tile", SwingConstants.CENTER);
        outTile.setIcon(DisplayBoard.imgFromTile(board.getOutTile())); // A change !!!!!
        currentPlayer = new JLabel("Tour de : Joueur " + _controller.getCurrentPlayerNum(), SwingConstants.CENTER);

        JButton rotate,left,up,right,down,endTurn;
        rotate = new JButton("rotate");
        left = new JButton("<");
        up = new JButton("^");
        right = new JButton(">");
        down = new JButton("v");
        endTurn = new JButton("finir");

        // Positionnement des composants
        GridBagConstraints gbc = new GridBagConstraints();

        // currentPlayer : tout à gauche, en haut
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weightx = 0.2;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(currentPlayer, gbc);

        // rotate : tout à gauche, centré verticalement
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.2;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(rotate, gbc);

    // tile : juste après currentPlayer, prend 2 colonnes et 2 lignes
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.gridheight = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        _mainPanel.add(outTile, gbc);

// left : à droite de tile, centré verticalement
        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.1;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(left, gbc);

// up : au-dessus de left, réduit en hauteur
        gbc.gridx = 4;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.PAGE_START;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(up, gbc);

// down : en dessous de left, réduit en hauteur
        gbc.gridx = 4;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.PAGE_END;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(down, gbc);

// right : à droite des boutons up et down, centré verticalement
        gbc.gridx = 5;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(right, gbc);

// endTurn : tout à droite, en bas
        gbc.gridx = 6;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.5;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.LAST_LINE_END;
        gbc.fill = GridBagConstraints.NONE;
        _mainPanel.add(endTurn, gbc);



    }
    public JPanel getMainPanel(){
        return _mainPanel;
    }

    @Override
    public void reactToNextPlayerTurn(Player nextPlayer, Tile outTile) {
        currentPlayer.setText("Tour de : Joueur " + _controller.getCurrentPlayerNum());
        //METTRE A JOUR L'IMAGE D'_outTile
        repaint();
    }

    @Override
    public void reactToRotate(model.Type type, Direction direction) {
        //METTRE A JOUR L'IMAGE DE _outTile
        repaint();
    }
}
