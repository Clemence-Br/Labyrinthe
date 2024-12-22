package view;

import controller.GameController;
import model.*;

import javax.swing.*;
import java.awt.*;

public class DisplayControls extends JFrame implements GameObserver {
    private JPanel _mainPanel; //le panel principal dans lequel sont tous les composants
    private JLabel currentPlayer; //Donne le joueur dont c'est le tour
    GameController _controller;

    public DisplayControls(GameController controller){
        _controller = controller;

        //Initialisation des composants
        // Panel de controle (tuile supplémentaire + rotation tuile + touches déplacement)
        _mainPanel = new JPanel(new GridBagLayout());

        currentPlayer = new JLabel("Tour de : Joueur " + _controller.getCurrentPlayerId(), SwingConstants.CENTER);

        JButton left,up,right,down,endTurn;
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
                controller.movePlayer(Direction.LEFT);
            });
            right.addActionListener(actionEvent -> {
                controller.movePlayer(Direction.RIGHT);
            });
            up.addActionListener(actionEvent -> {
                controller.movePlayer(Direction.TOP);
            });
            down.addActionListener(actionEvent -> {
                controller.movePlayer(Direction.BOTTOM);
            });

         */

            endTurn.addActionListener(actionEvent -> {
                controller.endTurn();
            });
    }

    /**
     * @return le panel principal contenant les autres composants
     */
    public JPanel getMainPanel(){
        return _mainPanel;
    }

    /**
     * Met a jour le label insiquant le joueur dont c'est le tour
     * @param nextPlayer le prochain joueur
     */
    @Override
    public void reactToNextPlayerTurn(Player nextPlayer) {
        currentPlayer.setText("Tour de : Joueur " + _controller.getCurrentPlayerId());
        repaint();
    }
}
