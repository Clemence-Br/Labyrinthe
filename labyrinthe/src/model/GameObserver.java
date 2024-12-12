package model;

public interface GameObserver {
    void reactToMove(int[] coord);
    void reactToNextGoal();
    void reactToNextPlayerTurn(Player nextPlayer);
    void initComponant(BoardGame boardGame);
}
