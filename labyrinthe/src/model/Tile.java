package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Tile {
    private Direction _orientation; //est ce que c'est utile comme on a les inputs ?
    private boolean[] _inputs; //True des cotes ou il y a un chemin
    private Goal _goal; //Objectif qui se site sur la tuile (peut etre null)
    private ArrayList<TileObserver> _observers;

    public Tile(boolean[] inputs){
        _observers = new ArrayList<>();
        _inputs = Arrays.copyOf(inputs, 4);
        _orientation = getRandomDirection();
        int rota = switch (_orientation) {
            case RIGHT -> 1;
            case BOTTOM -> 2;
            case LEFT -> 3;
            default -> 0;
        };
        for (int i = 0; i < rota; i++)
            rotate();
        _goal = null;
    }

    public Tile(boolean[] inputs,int orientation){
        _observers = new ArrayList<>();
        _inputs = Arrays.copyOf(inputs, 4);
        _orientation = Direction.values()[orientation];
        for (int i = 0; i < orientation; i++)
            rotate();
        _goal = null;
    }

    public Direction getOrientation() {
        return _orientation;
    }

    Goal getGoal(){
        return _goal;
    }
    void setGoal(Goal goal){
        _goal = goal;
    }

    /**
     * @return les inputs de la tuile
     */
    public boolean[] getInputs(){
        return _inputs;
    }

    /**
     * @return le type Type de tuile
     */
    public Type getType(){
        int counter = 0; //Nombre de true dans le tableau
        int iFirst = -1; //index du premier true
        int iSecond = -1; //index du deuxieme true
        for(int i = 0; i < 4 ; i++){
            if (_inputs[i]){
                counter ++;
                if (iFirst == -1){
                    iFirst = i;
                }
                else {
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
     * fait tourner la tuile de 90 degres dans le sens horaire
     */
    public void rotate(){
        //On met a jour _inputs
        boolean temp = _inputs[3]; // Sauvegarde du dernier élément
        for (int i = 3 ; i > 0; i--)
        {
            _inputs[i] = _inputs[i - 1]; //décalde chaque élément de 1 vers la droite
        }
        _inputs[0] = temp; // Déplace la dernière valeur en première position

        //Puis on met a jour orientation
        _orientation = Direction.values()[(_orientation.ordinal() + 1) % 4];
        notifyRotate();
    }

    /**
     * Choisit une direction aléatoire
     */
    public static Direction getRandomDirection() {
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
    public boolean getInputOnSide(Direction direction){
        return switch (direction) {
            case TOP -> _inputs[Direction.TOP.ordinal()];
            case RIGHT -> _inputs[Direction.RIGHT.ordinal()];
            case BOTTOM -> _inputs[Direction.BOTTOM.ordinal()];
            default ->  _inputs[Direction.LEFT.ordinal()];
        };
    }

    public void addTileObserver(TileObserver observer){
        _observers.add(observer);
    }

    private void notifyRotate(){
        for (TileObserver observer: _observers) {
            observer.reactToRotate();
        }
    }

}
