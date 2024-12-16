package model;

import java.util.ArrayList;
import java.util.Arrays;

public class Player {
    private int[] _position; //coordonnees (x,y) sur le plateau
    private ArrayList<Goal> _goals; //La liste des objectifs que le joueur doit récupérer
    private ArrayList<Goal> _goalsDone; //La liste des objectifs que le joueur a récupéré
    private ArrayList<PlayerObserver> _observers;

     Player(int[] coord, ArrayList<Goal> goals){
        _position = Arrays.copyOf(coord, 2);
        _goals = new ArrayList<>(goals);
        _goalsDone = new ArrayList<>();
        _observers = new ArrayList<>();
    }


     void move(int[] coord){
        _position[0] = coord[0];
        _position[1] = coord[1];
        notifyMove();
    }

     void nextGoal(){
        notifyNextGoal();
        if (!_goals.isEmpty())
            _goalsDone.add(_goals.remove(0));
        else{
            System.out.println("Gagné !");
            //Doit etre changé pcq on gagne que quand on revient au depart
            //On pourrait ajouter un objectif bleun jaune, rouge et vert sur
            // les cases de depart des joeueurs correspondants comme elles
            // sont fixes et ajouter rouge bleu ou vert à chaque joueur en dernier objectif
        }
    }

     Goal getCurrentGoal(){
        if (!_goals.isEmpty())
            return _goals.get(0);
        return null;
    }

    int[] getPosition(){
        return _position;
    }

    int getNbGoalsDone(){
        return _goalsDone.size();
    }

    Goal getNextGoal(){
        if (!_goals.isEmpty())
            return _goals.get(0);
        return null;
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
            obs.reactToNextGoal(_goals.get(0), _goals.size(), _goalsDone.size());
        }
    }

}
