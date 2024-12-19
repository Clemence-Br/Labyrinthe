package view;

import controller.BoardGameController;
import model.*;

import javax.swing.*;
import java.awt.*;

public class DisplayControls extends JFrame implements GameObserver {
    private JPanel _mainPanel;
    private JLabel currentPlayer;
    BoardGameController _controller;
    public DisplayControls(BoardGameController controller, BoardGame board){
        _controller = controller;

        //Initialisation des composants
        // Panel de controle (tuile supplémentaire + rotation tuile + touches déplacement)
        _mainPanel = new JPanel(new GridBagLayout());

        currentPlayer = new JLabel("Tour de : Joueur " + _controller.getCurrentPlayerNum(), SwingConstants.CENTER);

        JButton rotate,left,up,right,down,endTurn;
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

        /*
        left.addActionListener(actionEvent -> {
            System.out.println("fleche vers la gauche");
            controller.movePlayer(Direction.LEFT);

        });
        right.addActionListener(actionEvent -> {
            System.out.println("fleche vers la droite");
            controller.movePlayer(Direction.RIGHT);

        });
        up.addActionListener(actionEvent -> {
            System.out.println("fleche qui monte");
            controller.movePlayer(Direction.TOP);
        });
        down.addActionListener(actionEvent -> {
            System.out.println("fleche qui descend");
            controller.movePlayer(Direction.BOTTOM);
        });
        down.addActionListener(actionEvent -> {
            System.out.println("fleche qui descend");
            controller.movePlayer(Direction.BOTTOM);
        });
        */
        endTurn.addActionListener(actionEvent -> {
            System.out.println("bouton endturn");
            controller.endTurn();
        });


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
}
