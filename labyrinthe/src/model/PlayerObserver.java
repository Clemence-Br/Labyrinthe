package model;

public interface PlayerObserver {
    void reactToMove(int[] coord);
    void reactToNextGoal();
    void reactToNextPlayerTurn();
}
