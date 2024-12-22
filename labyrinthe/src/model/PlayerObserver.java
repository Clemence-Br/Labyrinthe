package model;

public interface PlayerObserver {
    /**
     * est appelee si le joueur se deplace
     * @param lastCoord ses coordonnées avant le deplacement
     * @param coord ses coordonnées actuelles (apres le deplacement)
     * @param id son identifiant pour le reconnaitre
     */
    void reactToMove(int[] lastCoord, int[] coord, int id);

    /**
     * est appelee si le joueur passe à son objectif suivant
     * @param newGoal son nouvel objectif
     * @param nbGoalsLeft le nombre d'objectifs qu'il lui reste
     * @param nbGoalsDone le nombre d'objecctifs qu'il a validés
     */
    void reactToNextGoal(Goal newGoal, int nbGoalsLeft, int nbGoalsDone);

    /**
     * est appelee si le joueur gagne
     */
    void reactToWin(int id);
}
