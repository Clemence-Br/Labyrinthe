package model;

public class BoardGame {
    private Tile[][] _tiles;
    private Tile _outTile;

    public BoardGame(){
        _tiles = new Tile[7][7];
    }

    int[] giveCoord(Tile tile){
        return null;
    }

    public Tile getTileAt(int[] coord){
        int x = coord[0];
        int y = coord[1];
        return _tiles[x][y];
    }

    public void moveLine(int index, Direction direction) {

    }



}
