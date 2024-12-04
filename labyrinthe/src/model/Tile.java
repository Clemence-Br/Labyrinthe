package model;

import java.util.ArrayList;
import java.util.Arrays;

public class Tile {
    private Direction _orientation; //est ce que c'est utile comme on a les inputs ?
    private boolean[] _inputs; //True des cotes ou il y a un chemin
    private int[] _coord; //coordonees (x,y) de la tuile sur le plateau
    private Goal _goal; //Objectif qui se site sur la tuile (peut etre null)
    private ArrayList<TileObserver> _observers;

    public Tile(boolean[] inputs, int[] coord, Direction direction){
        _orientation = direction;
        _inputs = Arrays.copyOf(inputs, 4);
        _coord  = Arrays.copyOf(coord, 2);
        _observers = new ArrayList<>();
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
     * donne les coordonnées (x,y) de la tuile
     * @return un tableau de 2 int contenant les coord
     */
    public int[] getPosition(){
        return _coord;
    }

    /**
     * fait tourner la tuile de 90 degres dans le sens horaire
     */
    public void rotate(){
        //On met a jour _inputs
        boolean temp = _inputs[4]; // Sauvegarde du dernier élément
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
     * decale la tuile d'une case du plateau dans la direction demandee, met a jour les coordonnees
     * @param direction la direction Side dans laquelle bouger la tuile
     */
    public void move(Direction direction){
        switch (direction){
            case TOP -> _coord[1] = _coord[1] + 1  ;
            case BOTTOM -> _coord[1] = _coord[1] - 1 ;
            case RIGHT -> _coord[0] = _coord[0] + 1 ;
            case LEFT -> _coord[0] = _coord[0] - 1 ;
        }
        if (_coord[0] < 0 || _coord[0] > 6 || _coord[1] < 0 || _coord[1] > 6){
            int[] coord = {-1,-1};
            setCoord(coord);
        }
        notifyMove();
    }

    /**
     * donne des nouvelles coordonnées à la tuile
     */
    public void setCoord(int[] coord){this._coord = coord;}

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

    private void notifyMove(){
        for (TileObserver observer :_observers) {
            observer.reactToIsMoved(_coord);
        }
    }

    private void notifyRotate(){
        for (TileObserver observer: _observers) {
            observer.reactToRotate();
        }
    }

}
