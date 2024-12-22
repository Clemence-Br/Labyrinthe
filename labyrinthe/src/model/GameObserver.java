package model;

public interface GameObserver {
    /**
     * reagis au passage au tour du joueur suivant
     * @param nextPlayer le prochain joueur
     */
    void reactToNextPlayerTurn(Player nextPlayer);
}
