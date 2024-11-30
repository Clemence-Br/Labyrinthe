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
        _observers = new ArrayList<>();
    }


    public void move(Direction direction){
        //on recupere la tuile sur laquell on est
        Tile current =  BoardGame.getTileAt(_position);
        //On cherche les coordonees de la case ou le joueur veut se rendre
        int[] nextCoord = new int[2];
        nextCoord[0] = _position[0];
        nextCoord[1] = _position[1];
        Direction otherDirection = Direction.RIGHT;
        switch (direction){
            case LEFT -> {
                nextCoord[0] -= 1;
                otherDirection = Direction.RIGHT;
            }
            case BOTTOM -> {
                nextCoord[1] -= 1;
                otherDirection = Direction.TOP;
            }
            case RIGHT -> {
                nextCoord[0] += 1;
                otherDirection = Direction.LEFT;
            }
            case TOP -> {
                nextCoord[1] += 1;
                otherDirection = Direction.BOTTOM;
            }
        }

        //On cherche la tuile correspondante
        Tile nextTile = BoardGame.getTileAt(nextCoord);

        //Puis on regarde si un chemin permet de s'y rendre
        if (current.getInputOnSide(direction) && nextTile.getInputOnSide(otherDirection)){
            _position[0] = nextCoord[0];
            _position[1] = nextCoord[1];
            notifyMove();
        }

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
