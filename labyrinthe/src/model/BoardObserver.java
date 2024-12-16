package model;

public interface BoardObserver {
    void reactToIsMoved(int index, Direction direction);
}
