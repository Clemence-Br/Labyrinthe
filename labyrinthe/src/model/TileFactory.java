package model;

public class TileFactory {
    TileFactory(){}

    /**
     * @return une tuile droite
     */
     Tile createTileStraight(){
        return new Tile(new boolean[]{true, false, true, false});
    }

    /**
     * @return une tuile d'angle
     */
     Tile createTileAngle(){
        return new Tile(new boolean[]{true, true, false, false});
    }

    /**
     * @return une tuile en T
     */
     Tile createTileT() {
        return new Tile(new boolean[]{true, true, true, false});
    }

     Tile createTileAngle(Direction orientation){
        return new Tile(new boolean[]{true, true, false, false},orientation);
    }

     Tile createTileT(Direction orientation) {
        return new Tile(new boolean[]{true, true, true, false}, orientation);
    }
}
