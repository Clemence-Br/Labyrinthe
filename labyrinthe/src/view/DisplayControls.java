package view;

import javax.swing.*;
import java.awt.*;

public class DisplayControls {
    private JPanel mainPanel;
    public DisplayControls(){
        // Panel de controle (tuile supplémentaire + rotation tuile + touches déplacement)
        mainPanel = new JPanel(new GridLayout(3,3));
        JLabel controlLabel = new JLabel("Display de contrôle", SwingConstants.CENTER);

        // Position du label de contrôle
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        mainPanel.add(controlLabel, gbc);
    }
    public JPanel getMainPanel(){
        return mainPanel;
    }

}
