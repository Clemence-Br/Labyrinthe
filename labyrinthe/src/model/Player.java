package model;

import java.util.ArrayList;

public class Player {
    private int[] _position; //coordonnees (x,y) sur le plateau
    private ArrayList<Goal> _goals; //La liste des objectifs que le joueur doit récupérer
    private int done; //Le nombre qu'il a déjà récupéré

    public Player(){}

    public void move(Side direction){}

    public void nextGoal(){
        _goals.remove(0);
        done ++;
    }
}
