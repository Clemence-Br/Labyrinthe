package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Tile {
    private boolean[] _inputs; //True des cotes ou il y a un chemin
    private Goal _goal; //Objectif qui se site sur la tuile (peut etre null)
    private ArrayList<TileObserver> _observers;

    /**
     * cree une tuile
     * @param inputs bool[4] contenant true si un chemin traverse ce coté, false sinon
     */
     Tile(boolean[] inputs){
        _observers = new ArrayList<>();
        _inputs = Arrays.copyOf(inputs, 4);
        Direction orientation = getRandomDirection();
        for (int i = 0; i < orientation.ordinal(); i++)
            rotate();
        _goal = null;
    }

    /**
     * creee une tuile en lui donnant une orientation
     * @param inputs bool[4] contenant true si un chemin traverse ce coté, false sinon
     * @param orientation la direction de son orientation de depart
     */
     Tile(boolean[] inputs, Direction orientation){
        _observers = new ArrayList<>();
        _inputs = Arrays.copyOf(inputs, 4);
        for (int i = 0; i < orientation.ordinal(); i++)
            rotate();
        _goal = null;
    }

    /**
     * @return le goal present sur cette tuile, null s'il n'y en a pas
     */
    public Goal getGoal(){
        return _goal;
    }

    /**
     * place un objectif sur la tuile
     * @param goal le goal a placer sur cette tuile
     */
    void setGoal(Goal goal){
        _goal = goal;
    }

    /**
     * @return les inputs de la tuile
     */
    boolean[] getInputs(){
        return _inputs;
    }

    /**
     * @return le type Type de tuile
     */
    public Type getType() {
        int counter = 0; //Nombre de true dans le tableau
        int iFirst = -1; //index du premier true
        int iSecond = -1; //index du deuxieme true
        for (int i = 0; i < 4; i++) {
            if (_inputs[i]) {
                counter++;
                if (iFirst == -1) {
                    iFirst = i;
                } else {
                    iSecond = i;
                }
            }
        }
        if (counter == 3){
            return Type.T;
        }
        else if ((iSecond - iFirst == 1 ) || (iFirst == 0 &&iSecond == 3 )){
            return Type.ANGLE;
        }
        return Type.STRAIGHT;
    }

    /**
     * @return la direction de la tuile
     */
    public Direction getOrientation() {
        if (getType() == Type.T) {
            if (_inputs[0] && _inputs[1] && _inputs[2] && !_inputs[3]) return Direction.TOP;
            if (!_inputs[0] && _inputs[1] && _inputs[2] && _inputs[3]) return Direction.RIGHT;
            if (_inputs[0] && !_inputs[1] && _inputs[2] && _inputs[3]) return Direction.BOTTOM;
            if (_inputs[0] && _inputs[1] && !_inputs[2] && _inputs[3]) return Direction.LEFT;
        }

        if (getType() == Type.ANGLE) {
            if (_inputs[0] && _inputs[1]) return Direction.TOP;
            if (_inputs[1] && _inputs[2]) return Direction.RIGHT;
            if (_inputs[2] && _inputs[3]) return Direction.BOTTOM;
            if (_inputs[3] && _inputs[0]) return Direction.LEFT;
        }

        if (getType() == Type.STRAIGHT) {
            if (_inputs[0] && _inputs[2]) return Direction.TOP;
            if (_inputs[1] && _inputs[3]) return Direction.RIGHT;
        }

        return null;
    }

    /**
     * fait tourner la tuile de 90 degres dans le sens horaire
     */
     void rotate(){
        //On met a jour _inputs
        boolean temp = _inputs[3]; // Sauvegarde du dernier élément
        for (int i = 3 ; i > 0; i--)
        {
            _inputs[i] = _inputs[i - 1]; //décalde chaque élément de 1 vers la droite
        }
        _inputs[0] = temp; // Déplace la dernière valeur en première position
        notifyRotate();
    }

    /**
     * Choisit une direction aléatoire
     */
     private Direction getRandomDirection() {
        Random rand = new Random();

        ArrayList<Direction> validDirections = new ArrayList<>();
        Collections.addAll(validDirections, Direction.values());
        return validDirections.get(rand.nextInt(validDirections.size()));
    }

    /**
     * permet de savoir si un chemin passe par un cote
     * @param direction le cote pour lequel on veut savoir
     * @return true si un chemin traverse se cote, false sinon
     */
     boolean doesPathCrossSide(Direction direction){
         System.out.println(_inputs[0]+";"+_inputs[1]+";"+_inputs[2]+";"+_inputs[3]);
        return switch (direction) {
            case TOP -> _inputs[Direction.TOP.ordinal()];
            case RIGHT -> _inputs[Direction.RIGHT.ordinal()];
            case BOTTOM -> _inputs[Direction.BOTTOM.ordinal()];
            default ->  _inputs[Direction.LEFT.ordinal()];
        };
    }

    /**
     * ajoute un observeur a la tuile
     * @param observer l'observeur a ajouter
     */
    public void addTileObserver(TileObserver observer){
        _observers.add(observer);
    }

    /**
     * notifie tous les observeurs lorsque la tuile tourne
     */
    private void notifyRotate(){
        for (TileObserver observer: _observers) {
            observer.reactToRotate(getType(), getOrientation(), getGoal());
        }
    }
}
