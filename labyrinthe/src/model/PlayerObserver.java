package model;

public interface PlayerObserver {
    void reactToMove(int[] lastCoord, int[] coord, int id);
    void reactToNextGoal(Goal newGoal, int nbGoalsLeft, int nbGoalsDone);
    void reactToWin();
}
