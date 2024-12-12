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

        mainPanel = new JPanel(new GridLayout(2, 2));

        /**
         * Joueur 1
         */
        //Conteneur de J1
        p1 = new JPanel(new GridLayout(4, 1));
        p1.setOpaque(true);
        p1.setBackground(new Color(98, 160, 234));
        mainPanel.add(p1);

        //Infos de J1
        pseudo1 = new JLabel("Joueur 1", SwingConstants.CENTER);
        currentObj1 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(0), SwingConstants.CENTER);
        nbGoalsDone1 = new JLabel("Nombre d'objectifs passés "+ _controller.getNbGoalsDone(0), SwingConstants.CENTER);
        nbLeftGoals1 = new JLabel("Nombre d'objectifs restants: "+(6 - _controller.getNbGoalsDone(0)), SwingConstants.CENTER);

        //Ajouts au conteneur
        p1.add(pseudo1);
        p1.add(currentObj1);
        p1.add(nbGoalsDone1);
        p1.add(nbLeftGoals1);


        /**
         * Joueur 2
         */
        //Conteneur de J2
        p2 = new JPanel(new GridLayout(4, 1));
        p2.setOpaque(true);
        p2.setBackground(new Color(87, 227, 137));
        mainPanel.add(p2);

        //Infos de J2
        pseudo2 = new JLabel("Joueur 2", SwingConstants.CENTER);
        currentObj2 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(1), SwingConstants.CENTER);
        nbGoalsDone2 = new JLabel("Nombre d'objectifs passés "+ _controller.getNbGoalsDone(1), SwingConstants.CENTER);
        nbLeftGoals2 = new JLabel("Nombre d'objectifs restants: "+(6 - _controller.getNbGoalsDone(1)), SwingConstants.CENTER);

        //Ajouts au conteneur
        p2.add(pseudo2);
        p2.add(currentObj2);
        p2.add(nbGoalsDone2);
        p2.add(nbLeftGoals2);


        /**
         * Joueur 3
         */
        p3 = new JPanel(new GridLayout(4, 1));
        p3.setOpaque(true);
        p3.setBackground(new Color(248, 228, 92));
        mainPanel.add(p3);

        pseudo3 = new JLabel("Joueur 3", SwingConstants.CENTER);
        currentObj3 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(2), SwingConstants.CENTER);
        nbGoalsDone3 = new JLabel("Nombre d'objectifs passés "+  _controller.getNbGoalsDone(2), SwingConstants.CENTER);
        nbLeftGoals3 = new JLabel("Nombre d'objectifs restants: "+(6 - _controller.getNbGoalsDone(2)), SwingConstants.CENTER);

        p3.add(pseudo3);
        p3.add(currentObj3);
        p3.add(nbGoalsDone3);
        p3.add(nbLeftGoals3);


        /**
         * Joueur 4
         */
        p4 = new JPanel(new GridLayout(4, 1));
        p4.setOpaque(true);
        p4.setBackground(new Color(237, 51, 59));
        mainPanel.add(p4);

        pseudo4 = new JLabel("Joueur 4", SwingConstants.CENTER);
        currentObj4 = new JLabel("Goal actuel (image): "+ _controller.getCurrentGoal(3), SwingConstants.CENTER);
        nbGoalsDone4 = new JLabel("Nombre d'objectifs passés "+ _controller.getNbGoalsDone(3), SwingConstants.CENTER);
        nbLeftGoals4 = new JLabel("Nombre d'objectifs restants: "+(6- _controller.getNbGoalsDone(3)), SwingConstants.CENTER);

        p4.add(pseudo4);
        p4.add(currentObj4);
        p4.add(nbGoalsDone4);
        p4.add(nbLeftGoals4);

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
