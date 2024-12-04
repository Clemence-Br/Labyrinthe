package model;

import java.util.ArrayList;
import java.util.Collections;

public class BoardGame {
    private Tile[][] _tiles;
    private Tile _outTile;
    private ArrayList<int[]> _dispoCoord;

    public BoardGame(){
        _tiles = new Tile[7][7];
        _dispoCoord = new ArrayList<>();
        for (int i = 0 ; i < 7 ; i ++){
            for (int j = 0 ; j < 7 ; j++ ){
                int[] coord = new int[2];
                coord[i] = i;  // Coordonnée de ligne
                coord[j] = j;  // Coordonnée de colonne
                _dispoCoord.add(coord);
            }
        }
        Collections.shuffle(_dispoCoord);  // Mélange les éléments de la liste
        _outTile = null;
    }

    int[] giveCoord(Tile tile){
        if (!_dispoCoord.isEmpty()){
            return _dispoCoord.remove(0);
        }
        return null;
    }

    public Tile getTileAt(int[] coord){
        int x = coord[0];
        int y = coord[1];
        return _tiles[x][y];
    }

    public void moveLine(int index, Direction direction) {
        int startX = 0, startY = 0;
        int endX = 6, endY = 6;
        int incrementX = 1, incrementY = 1;
        Tile nextOut; //La tuile qui va sortir du plateau
        // Définir les coordonnées de départ et d'arrivée en fonction de la direction
        switch (direction) {
            case RIGHT -> { // On se déplace de gauche à droite
                startY = index;
                endX = 6;
            }
            case LEFT -> { // On se déplace de droite à gauche
                startX = 6;
                startY = index;
                endX = 0;
                incrementX = -1;
            }
            case BOTTOM -> { // On se déplace de haut en bas
                startX = index;
                startY = 6;
                endY = 0;
                incrementY = -1;
            }
            case TOP -> { // On se déplace de bas en haut
                startX = index;
                endY = 6;
            }
        }

        nextOut = getTileAt(new int[]{startX, startY});

        // Déplacer chaque tuile dans la direction
        if (direction == Direction.LEFT || direction == Direction.RIGHT) {
            for (int i = startX; i <= endX; i += incrementX) { //On se deplace sur une ligne
                getTileAt(new int[]{i, startY}).move(direction);
            }
            _outTile.setCoord(new int[]{endX, index}); //Ajouter la tuile dehors
        } else if (direction == Direction.TOP || direction == Direction.BOTTOM) {
            for (int i = startY; i <= endY; i += incrementY) { //On se deplace sur une colonne
                getTileAt(new int[]{startX, i}).move(direction);
            }
            _outTile.setCoord(new int[]{index, endY}); //Ajouter la tuile dehors
        }

        _outTile = nextOut;
    }


}
