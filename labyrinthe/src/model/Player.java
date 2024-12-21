package model;

import java.util.ArrayList;
import java.util.Arrays;

public class Player {
    public int _id;
    private int[] _position; //coordonnees (x,y) sur le plateau
    private ArrayList<Goal> _goals; //La liste des objectifs que le joueur doit récupérer
    private ArrayList<Goal> _goalsDone; //La liste des objectifs que le joueur a récupéré
    private ArrayList<PlayerObserver> _observers;

     Player(int[] coord, ArrayList<Goal> goals, int id){
         _id = id;
        _position = Arrays.copyOf(coord, 2);
        _goals = new ArrayList<>(goals);
        _goalsDone = new ArrayList<>();
        _observers = new ArrayList<>();
    }


     void move(int[] coord){
         int[] lastCoord = _position.clone();
        _position[0] = coord[0];
        _position[1] = coord[1];
         System.out.println("last coord:"+lastCoord[0]+";"+lastCoord[1]);
         System.out.println("param coord:"+coord[0]+";"+coord[1]);
         System.out.println("nouv coord:"+_position[0]+";"+_position[1]);

         notifyMove(lastCoord);
    }

     void nextGoal(){
        notifyNextGoal();
        if (!_goals.isEmpty())
            _goalsDone.add(_goals.remove(0));
        else{
            System.out.println("Gagné !"); //Leur dernier objectif se trouve sur leur case de départ
        }
    }

     Goal getCurrentGoal(){
        if (!_goals.isEmpty())
            return _goals.get(0);
        return null;
    }

    int[] getPosition(){
        return _position.clone();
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

    private void notifyMove(int[] lastCoord){
        for (PlayerObserver obs: _observers) {
            obs.reactToMove(lastCoord, _position, _id);
        }
    }

    private void notifyNextGoal(){
        for (PlayerObserver obs: _observers) {
            obs.reactToNextGoal(_goals.get(0), _goals.size(), _goalsDone.size());
        }
    }

    private void notifyWin(){
        for (PlayerObserver obs: _observers) {
            obs.reactToWin();
        }
    }

}
