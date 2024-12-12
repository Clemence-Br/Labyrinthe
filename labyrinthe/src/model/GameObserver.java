package model;

public interface GameObserver {
    void reactToMove(int[] coord);
    void reactToNextGoal();
    void reactToNextPlayerTurn();
    void initComponant(BoardGame boardGame);
}
