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
        setSize(1400, 1000);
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

        // Panel qui englobe le jeu
        GridBagConstraints gbc = new GridBagConstraints();

      // Positionnement des composants
        // Position de la grille (gauche)
        gbc.gridx = 0;                 // Colonne 0
        gbc.gridy = 0;                 // Ligne 0
        gbc.gridwidth = 2;             // Prend deux colonnes (2/3 de la largeur)
        gbc.gridheight = 3;            // Prend trois lignes (3/4 de la hauteur)
        gbc.weightx = 2.0;             // Poids horizontal (2/3)
        gbc.weighty = 3.0;             // Poids vertical (3/4)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(pBoard, gbc);

        // Configuration de Control Display
        gbc.gridx = 0;                 // Colonne 0
        gbc.gridy = 3;                 // Ligne 3 (en dessous de `grid`)
        gbc.gridwidth = 2;             // Prend deux colonnes (2/3 de la largeur)
        gbc.gridheight = 1;            // Prend une ligne (1/4 de la hauteur)
        gbc.weightx = 2.0;             // Poids horizontal (2/3)
        gbc.weighty = 1.0;             // Poids vertical (1/4)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(pControls, gbc);

        // Configuration des infos des joueurs
        gbc.gridx = 2;                 // Colonne 2 (tiers droit)
        gbc.gridy = 0;                 // Ligne 0
        gbc.gridwidth = 1;             // Prend une colonne (1/3 de la largeur)
        gbc.gridheight = 4;            // Prend toutes les lignes (4/4 de la hauteur)
        gbc.weightx = 1.0;             // Poids horizontal (1/3)
        gbc.weighty = 4.0;             // Poids vertical (toute la hauteur)
        gbc.fill = GridBagConstraints.BOTH; // Remplit l'espace disponible
        mainPanel.add(pPlayers, gbc);

        setContentPane(mainPanel);
        setVisible(true);
    }
}
