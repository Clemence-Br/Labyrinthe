package view;

import controller.BoardGameController;
import model.PlayerObserver;
import model.TileObserver;

import javax.swing.*;
import java.awt.*;

public class DisplayPlayer extends JFrame implements PlayerObserver{
    BoardGameController _controller;
    JPanel mainPanel;
    JPanel p1, p2, p3,p4;
    JLabel pseudo1, pseudo2, pseudo3, pseudo4;
    JLabel currentObj1, currentObj2, currentObj3, currentObj4;
    JLabel nbGoalsDone1, nbGoalsDone2, nbGoalsDone3, nbGoalsDone4;
    JLabel nbLeftGoals1, getNbLeftGoals2, getNbLeftGoals3, getNbLeftGoals4;

    public DisplayPlayer(BoardGameController controller){
        //Pour le test
        //A supp plus tard

        super("Joueurs");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //Fin de à supp plus tard


        _controller = controller;

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH; // BOTH = les composants remplissent l'espace
        gbc.gridx = 0;
        gbc.gridy = 0;

        mainPanel = new JPanel(new GridLayout(2, 2));

        p1 = new JPanel(new GridLayout(4, 1));
        mainPanel.add(p1,gbc);

        pseudo1 = new JLabel("Joueur 1", SwingConstants.CENTER);

        currentObj1 = new JLabel();
        currentObj1.setBackground(new Color(200));

        nbGoalsDone1 = new JLabel("Nombre d'objectifs passés "+ (6 - _controller.getNbGoalsDone(1)), SwingConstants.CENTER);
        nbLeftGoals1 = new JLabel("Nombre d'objectifs restants: "+_controller.getNbGoalsDone(1), SwingConstants.CENTER);


        p1.add(pseudo1, gbc);
        gbc.gridy ++;
        p1.add(currentObj1, gbc);
        gbc.gridy ++;
        p1.add(nbGoalsDone1, gbc);
        gbc.gridy ++;
        p1.add(nbLeftGoals1, gbc);


        setContentPane(mainPanel);
        setVisible(true);
    }


    @Override
    public void reactToMove(int[] coord) {

    }

    @Override
    public void reactToNextGoal() {

    }
}
