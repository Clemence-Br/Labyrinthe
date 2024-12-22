package view;

import controller.GameController;
import model.Goal;
import model.PlayerObserver;

import javax.swing.*;
import java.awt.*;

public class DisplayEnd extends JFrame implements PlayerObserver {
    JLabel label;

    /**
     * cree l'ecran de fin du jeu
     * @param controller le controlleur du jeu
     */
    public DisplayEnd(GameController controller){
        super("Game Over");
        setSize(600, 300);
        setLocationRelativeTo(null);  // Centre la fenêtre à l'écran
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Création du panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());  // Nouveau panel

        // Création du label
        label = new JLabel(" Joueur " + controller.getCurrentPlayerId() + " a gagné la partie ! ", JLabel.CENTER); // Label centré
        label.setForeground(Color.GREEN);  // Couleur du texte en bleu
        label.setBackground(Color.GRAY);  // Fond jaune
        label.setOpaque(true);
        mainPanel.add(label,BorderLayout.CENTER);  // Ajout du label au panel

        // Définition du content pane avec mainPanel
        setContentPane(mainPanel);
    }

    @Override
    public void reactToMove(int[] lastCoord, int[] coord, int id){
        //Rien à faire
    }

    @Override
    public void reactToNextGoal(Goal newGoal, int nbGoalsLeft, int nbGoalsDone) {
        //Rien à faire
    }

    /**
     * rends visible l'ecran de fin quand un joueur gagne
     * @param id l'identifiant du gagnant
     */
    @Override
    public void reactToWin(int id) {
        label.setText(" Joueur " + id + " a gagné la partie ! ");
        // Affichage de la fenêtre
        repaint();
        setVisible(true);
    }
}
