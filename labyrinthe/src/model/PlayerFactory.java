package model;

import java.util.ArrayList;
import java.util.Collections;

public class PlayerFactory {
    private static ArrayList<Goal> _freeGoals ;
     PlayerFactory(){
        _freeGoals = new ArrayList<>(28);
        Goal[] goals = Goal.values();
        Collections.addAll(_freeGoals, goals);
        //On enleve les objectifs de retour à la ce départ
         if (_freeGoals.size() > 4)
             _freeGoals.subList(_freeGoals.size() - 4, _freeGoals.size()).clear();
        Collections.shuffle(_freeGoals);
    }

     ArrayList<Goal> createSubGoalsList(int nbObj){
        if (_freeGoals.size() >= nbObj){
            ArrayList<Goal> toGive = new ArrayList<>(_freeGoals.subList(0,nbObj));
            _freeGoals.subList(0,nbObj).clear();
            return toGive;
        }
        return null;
    }

     Player createPlayerLeftUp(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_BLUE);
         return new Player(new int[]{3, 3},goals,1);
     }

     Player createPlayerLeftDown(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_YELLOW);
         return new Player(new int[]{0, 6},goals, 3);
     }

     Player createPlayerRightUp(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_GREEN);
         return new Player(new int[]{6, 0},goals, 2);
     }

     Player createPlayerRightDown(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_RED);
         return new Player(new int[]{6, 6},goals, 4);
     }
}
