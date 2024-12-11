package view;

import controller.BoardGameController;
import model.PlayerObserver;

import javax.swing.*;
import java.awt.*;

public class DisplayPlayer extends JFrame implements PlayerObserver{
    BoardGameController _controller;
    JPanel mainPanel;
    JPanel p1, p2, p3,p4;
    JLabel pseudo1, pseudo2, pseudo3, pseudo4;
    JLabel currentObj1, currentObj2, currentObj3, currentObj4;
    JLabel nbGoalsDone1, nbGoalsDone2, nbGoalsDone3, nbGoalsDone4;
    JLabel nbLeftGoals1, nbLeftGoals2, nbLeftGoals3, nbLeftGoals4;

    public DisplayPlayer(BoardGameController controller){
        //Pour le test
        //A supp plus tard

        super("Joueurs");
        setSize(500, 1000);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Fin de à supp plus tard


        _controller = controller;

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH; // BOTH = les composants remplissent l'espace

        mainPanel = new JPanel(new GridLayout(2, 2));

        /**
         * Joueur 1
         */
        //Mise en place des contraintes
        gbc.gridx = 0;
        gbc.gridy = 0;

        //Conteneur de J1
        p1 = new JPanel(new GridLayout(4, 1));
        mainPanel.add(p1,gbc);

        //Infos de J1
        pseudo1 = new JLabel("Joueur 1", SwingConstants.CENTER);
        currentObj1 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(0), SwingConstants.CENTER);
        currentObj1.setOpaque(true);
        currentObj1.setBackground(new Color(0,254,0));
        nbGoalsDone1 = new JLabel("Nombre d'objectifs passés "+ _controller.getNbGoalsDone(0), SwingConstants.CENTER);
        nbLeftGoals1 = new JLabel("Nombre d'objectifs restants: "+(6 - _controller.getNbGoalsDone(0)), SwingConstants.CENTER);

        //Ajouts au conteneur
        p1.add(pseudo1, gbc);
        gbc.gridy ++;
        p1.add(currentObj1, gbc);
        gbc.gridy ++;
        p1.add(nbGoalsDone1, gbc);
        gbc.gridy ++;
        p1.add(nbLeftGoals1, gbc);


        /**
         * Joueur 2
         */
        //Mise en place des contraintes
        gbc.gridx = 1;
        gbc.gridy = 0;

        //Conteneur de J2
        p2 = new JPanel(new GridLayout(4, 1));
        mainPanel.add(p2,gbc);

        //Infos de J2
        pseudo2 = new JLabel("Joueur 2", SwingConstants.CENTER);
        currentObj2 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(1), SwingConstants.CENTER);
        currentObj2.setOpaque(true);
        currentObj2.setBackground(new Color(0,254,0));
        nbGoalsDone2 = new JLabel("Nombre d'objectifs passés "+ _controller.getNbGoalsDone(1), SwingConstants.CENTER);
        nbLeftGoals2 = new JLabel("Nombre d'objectifs restants: "+(6 - _controller.getNbGoalsDone(1)), SwingConstants.CENTER);

        //Ajouts au conteneur
        p2.add(pseudo2, gbc);
        gbc.gridy ++;
        p2.add(currentObj2, gbc);
        gbc.gridy ++;
        p2.add(nbGoalsDone2, gbc);
        gbc.gridy ++;
        p2.add(nbLeftGoals2, gbc);


        /**
         * Joueur 3
         */
        gbc.gridx = 0;
        gbc.gridy = 1;

        p3 = new JPanel(new GridLayout(4, 1));
        mainPanel.add(p3,gbc);

        pseudo3 = new JLabel("Joueur 3", SwingConstants.CENTER);
        currentObj3 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(2), SwingConstants.CENTER);
        currentObj3.setOpaque(true);
        currentObj3.setBackground(new Color(0,254,0));
        nbGoalsDone3 = new JLabel("Nombre d'objectifs passés "+  _controller.getNbGoalsDone(2), SwingConstants.CENTER);
        nbLeftGoals3 = new JLabel("Nombre d'objectifs restants: "+(6 - _controller.getNbGoalsDone(2)), SwingConstants.CENTER);

        gbc.gridy = 0;
        p3.add(pseudo3, gbc);
        gbc.gridy ++;
        p3.add(currentObj3, gbc);
        gbc.gridy ++;
        p3.add(nbGoalsDone3, gbc);
        gbc.gridy ++;
        p3.add(nbLeftGoals3, gbc);


        /**
         * Joueur 4
         */
        gbc.gridx = 1;
        gbc.gridy = 1;

        p4 = new JPanel(new GridLayout(4, 1));
        mainPanel.add(p4,gbc);

        pseudo4 = new JLabel("Joueur 4", SwingConstants.CENTER);
        currentObj4 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(3), SwingConstants.CENTER);
        currentObj4.setOpaque(true);
        currentObj4.setBackground(new Color(0,254,0));
        nbGoalsDone4 = new JLabel("Nombre d'objectifs passés "+ _controller.getNbGoalsDone(3), SwingConstants.CENTER);
        nbLeftGoals4 = new JLabel("Nombre d'objectifs restants: "+(6- _controller.getNbGoalsDone(3)), SwingConstants.CENTER);

        gbc.gridy = 0;
        p4.add(pseudo4, gbc);
        gbc.gridy ++;
        p4.add(currentObj4, gbc);
        gbc.gridy ++;
        p4.add(nbGoalsDone4, gbc);
        gbc.gridy ++;
        p4.add(nbLeftGoals4, gbc);

        //Pour test
        setContentPane(mainPanel);
        setVisible(true);
    }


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
