package view;

import controller.BoardGameController;

import javax.swing.*;
import java.awt.*;

public class DisplayGame extends JFrame {
    private JPanel mainPanel;
    private JPanel pPlayers, pBoard, pControls;
    private BoardGameController _controller;
    private DisplayPlayers _dPlayers;
    private DisplayBoard _dBoard;
    private DisplayControls _dControls;

    public DisplayGame (BoardGameController controller, DisplayPlayers players, DisplayBoard board, DisplayControls controls){
        super("Labyrinthe");
        setSize(1800, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Instanciation
        _controller = controller;
        _dPlayers = players;
        _dBoard = board;
        _dControls = controls;

        pPlayers = _dPlayers.getMainPanel();
        pBoard = _dBoard.getMainPanel();
        pControls = _dControls.getMainPanel();

        mainPanel = new JPanel(new GridBagLayout());

        pBoard.setPreferredSize(new Dimension(800, 1000)); // Exemple pour moitié de l'écran
        pPlayers.setPreferredSize(new Dimension(800, 600));

        GridBagConstraints gbc = new GridBagConstraints();
// Configuration de pBoard (moitié gauche)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;             // Une seule colonne (moitié gauche)
        gbc.gridheight = 4;
        gbc.weightx = 0.5;             // Poids horizontal à exactement 0.5
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(pBoard, gbc);

// Configuration de pPlayers (moitié droite, en haut)
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 2;
        gbc.weightx = 0.5;             // Poids horizontal à exactement 0.5
        gbc.weighty = 0.6;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(pPlayers, gbc);

// Configuration de pControls (moitié droite, en bas)
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridheight = 2;
        gbc.weightx = 0.5;             // Poids horizontal égal pour garantir l'équilibre
        gbc.weighty = 0.4;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(pControls, gbc);

        setContentPane(mainPanel);
        setVisible(true);
    }
}
