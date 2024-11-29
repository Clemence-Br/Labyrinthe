package model;

public interface TileObserver {
    void reactToIsMoved(int[] coord);
    void reactToRotate();
}
