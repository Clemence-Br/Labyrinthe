package model;

import java.util.ArrayList;
import java.util.Collections;

public class PlayerFactory {
    private static ArrayList<Goal> _freeGoals ;
    public PlayerFactory(){
        _freeGoals = new ArrayList<>(24);
        Goal[] goals = Goal.values();
        Collections.addAll(_freeGoals, goals);
        Collections.shuffle(_freeGoals);
    }

    public ArrayList<Goal> createSubGoalsList(int nbObj){
        if (_freeGoals.size() >= nbObj){
            ArrayList<Goal> toGive = new ArrayList<>(_freeGoals.subList(0,nbObj));
            _freeGoals.subList(0,nbObj).clear();
            return toGive;
        }
        return null;
    }

    public Player createPlayerLeftUp(){return new Player(new int[]{0, 7},createSubGoalsList(6));}

    public Player createPlayerLeftDown(){return new Player(new int[]{0, 0},createSubGoalsList(6));}

    public Player createPlayerRightUp(){return new Player(new int[]{7, 7},createSubGoalsList(6));}

    public Player createPlayerRightDown(){return new Player(new int[]{7, 0},createSubGoalsList(6));}
}
