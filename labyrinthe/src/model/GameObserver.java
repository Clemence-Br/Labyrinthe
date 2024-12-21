package model;

public interface GameObserver {
    /**
     * reagis au passage au tour du joueur suivant
     * @param nextPlayer le prochain joueur
     * @param outTile la tuiles non placee
     */
    void reactToNextPlayerTurn(Player nextPlayer, Tile outTile);
}
