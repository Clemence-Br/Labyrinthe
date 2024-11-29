package view;

import model.PlayerObserver;
import model.TileObserver;

import javax.swing.*;

public class DisplayBoard extends JFrame implements TileObserver, PlayerObserver {

    public DisplayBoard(){

    }


    /**
     * quand une tuile est deplacee
     * @param coord un int[2] representant les coordonnées (x,y) de la destination
     */
    @Override
    public void reactToIsMoved(int[] coord) {

    }

    @Override
    public void reactToRotate() {

    }

    /**
     * quand le joueur se deplace
     * @param coord un int[2] representant les coordonnées (x,y) de la destination
     */
    @Override
    public void reactToMove(int[] coord) {

    }

    @Override
    public void reactToNextGoal() {

    }
}
