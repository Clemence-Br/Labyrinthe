package model;

public interface TileObserver {
    /**
     * est appelee lorsque la tuile est tournée
     * @param type son type
     * @param orientation la direction dans laquelle elle est orientee
     * @param goal l'objectif se trouvant sur cette tuile
     */
    void reactToRotate(Type type, Direction orientation, Goal goal);
}
