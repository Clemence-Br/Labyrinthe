package model;

public interface TileObserver {
    void reactToRotate(Type type, Direction orientation, Goal goal);
}
