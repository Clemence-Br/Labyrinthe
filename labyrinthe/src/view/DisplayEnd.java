package view;

import controller.BoardGameController;

import javax.swing.*;
import java.awt.*;

public class DisplayEnd extends JFrame {
    private BoardGameController _controller;

    public DisplayEnd(BoardGameController controller){
        super("Game Over");
        setSize(600, 300);
        setLocationRelativeTo(null);  // Centre la fenêtre à l'écran
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        _controller = controller;

        // Création du panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());  // Nouveau panel

        // Création du label
        JLabel label = new JLabel(" Joueur " + controller.getCurrentPlayerNum() + " a gagné la partie ! ", JLabel.CENTER); // Label centré
        label.setForeground(Color.GREEN);  // Couleur du texte en bleu
        label.setBackground(Color.GRAY);  // Fond jaune
        label.setOpaque(true);
        mainPanel.add(label,BorderLayout.CENTER);  // Ajout du label au panel

        // Définition du content pane avec mainPanel
        setContentPane(mainPanel);

        // Affichage de la fenêtre
        setVisible(true);

    }
}
