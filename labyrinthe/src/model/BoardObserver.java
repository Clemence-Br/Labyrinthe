package model;

public interface BoardObserver {
    /**
     * methode de la reaction des observeurs lorsqu'une ligne du plateau est deplacee
     * @param index l'index de la ligne ou colonne ou il y a le mouvement (int entre 0 et 6)
     * @param direction la direction Direction du mouvement
     */
    void reactToIsMoved(int index, Direction direction);
}
