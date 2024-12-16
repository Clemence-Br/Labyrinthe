package model;

public interface PlayerObserver {
    void reactToMove(int[] coord);
    void reactToNextGoal(Goal newGoal, int nbGoalsLeft, int nbGoalsDone);
    void reactToWin();
}
