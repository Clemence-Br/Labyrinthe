package model;

public class TileFactory {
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

    /**
     * cree une tuile en angle
     * @param orientation direction de son orientation de depart
     * @return une tuile en avec un chemin en angle orientee
     */
     Tile createTileAngle(Direction orientation){
        return new Tile(new boolean[]{true, true, false, false},orientation);
    }

    /**
     * cree une tuile en T
     * @param orientation direction de son orientation de depart
     * @return une tuile en avec un chemin en T orientee
     */
     Tile createTileT(Direction orientation) {
        return new Tile(new boolean[]{true, true, true, false}, orientation);
    }
}
