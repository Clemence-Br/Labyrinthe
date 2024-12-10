package model;

import java.util.ArrayList;
import java.util.Arrays;

public class Player {
    private int[] _position; //coordonnees (x,y) sur le plateau
    private ArrayList<Goal> _goals; //La liste des objectifs que le joueur doit récupérer
    private ArrayList<Goal> _goalsDone; //La liste des objectifs que le joueur a récupéré
    private ArrayList<PlayerObserver> _observers;

    public Player(int[] coord){
        _position = Arrays.copyOf(coord, 2);
        _goals = new ArrayList<Goal>();
        /**
         * TEMPORAIRE
         */
        _goals.add(Goal.BAGUETTE);
        _goalsDone = new ArrayList<Goal>();
        _goals.add(Goal.CHEESECAKE);
        _goals.add(Goal.CUPCAKE);
        _goals.add(Goal.GLACE);
        /**
         * TEMPORAIRE
         */
        _observers = new ArrayList<>();
    }


    public void move(int[] coord){
        _position[0] = coord[0];
        _position[1] = coord[1];
        notifyMove();
    }

    public void nextGoal(){
        notifyNextGoal();
        _goalsDone.add(_goals.remove(0));
    }

    public int[] getPosition(){
        return _position;
    }

    public int getNbGoalsDone(){
        return _goalsDone.size();
    }

    public Goal getNextGoal(){return _goals.get(0);
    }

    public void addPlayerObserver(PlayerObserver observer){
        _observers.add(observer);
    }

    private void notifyMove(){
        for (PlayerObserver obs: _observers) {
            obs.reactToMove(_position);
        }
    }

    private void notifyNextGoal(){
        for (PlayerObserver obs: _observers) {
            obs.reactToNextGoal();
        }
    }

}
