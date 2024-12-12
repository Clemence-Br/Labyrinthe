package model;

public class TileFactory {
    public TileFactory(){}

    /**
     * @return une tuile droite
     */
    public Tile createTileStraight(){
        return new Tile(new boolean[]{true, false, true, false});
    }

    /**
     * @return une tuile d'angle
     */
    public Tile createTileAngle(){
        return new Tile(new boolean[]{true, true, false, false});
    }

    /**
     * @return une tuile en T
     */
    public Tile createTileT() {
        return new Tile(new boolean[]{true, true, true, false});
    }

    public Tile createTileAngle(int orienation){
        return new Tile(new boolean[]{true, true, false, false},orienation);
    }

    public Tile createTileT(int orientation) {
        return new Tile(new boolean[]{false, true, true, true}, orientation);
    }
}
