package model;

import java.util.ArrayList;
import java.util.Collections;

public class PlayerFactory {
    private static ArrayList<Goal> _freeGoals ; //les objectifs qui n'on pas encore été attribués

    /**
     * cree une factory qui instancie des joueurs
     */
     PlayerFactory(){
        _freeGoals = new ArrayList<>(28);
        Goal[] goals = Goal.values();
        Collections.addAll(_freeGoals, goals);
        //On enleve les objectifs de retour à la case départ
         if (_freeGoals.size() > 4)
             _freeGoals.subList(_freeGoals.size() - 4, _freeGoals.size()).clear();
        Collections.shuffle(_freeGoals);
    }

    /**
     * cree une sous-liste d'objectifs à attribuer à partir des objectifs non attribués
     * @param nbObj le nombre d'objectifs à mettre dans la liste
     * @return une sous-liste de goals de longeur nbObj
     */
     ArrayList<Goal> createSubGoalsList(int nbObj){
        if (_freeGoals.size() >= nbObj){
            ArrayList<Goal> toGive = new ArrayList<>(_freeGoals.subList(0,nbObj));
            _freeGoals.subList(0,nbObj).clear();
            return toGive;
        }
        return null;
    }

    /**
     * @return le joueur commencant dans le coin en haut à gauche
     */
     Player createPlayerLeftUp(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_BLUE);
         return new Player(new int[]{0, 0},goals,1);
     }

    /**
     * @return le joueur commencant dans le coin en bas à gauche
     */
     Player createPlayerLeftDown(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_YELLOW);
         return new Player(new int[]{0, 6},goals, 3);
     }

    /**
     * @return le joueur commencant dans le coin en haut à droite
     */
     Player createPlayerRightUp(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_GREEN);
         return new Player(new int[]{6, 0},goals, 2);
     }

    /**
     * @return le joueur commencant dans le coin en bas à droite
     */
     Player createPlayerRightDown(){
         ArrayList<Goal> goals = createSubGoalsList(6);
         goals.add(Goal.START_RED);
         return new Player(new int[]{6, 6},goals, 4);
     }
}
