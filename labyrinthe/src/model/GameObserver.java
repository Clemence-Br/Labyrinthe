package model;

public interface GameObserver {
    void reactToNextPlayerTurn(Player nextPlayer, Tile outTile);
    void initComponant(BoardGame boardGame);
}
