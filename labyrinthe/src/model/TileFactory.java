package model;

public class TileFactory {
    public TileFactory(){}

    /**
     * @return une tuile droite
     * @param coord et direction de la tuile
     */
    public Tile createTileStraight(int[] coord, Direction direction){
        boolean[] inputs = new boolean[]{false, false, false, false};
        switch (direction){
            case TOP, BOTTOM :
                inputs[0] = true;
                inputs[3] = true;
            case RIGHT, LEFT:
                inputs[2] = true;
                inputs[4] = true;
        }
        return new Tile(inputs, coord, direction);
    }

    /**
     * @return une tuile d'angle
     * @param coord et direction de la tuile
     */
    public Tile createTileAngle(int[] coord, Direction direction){
        boolean[] inputs = new boolean[]{false, false, false, false};
        switch (direction){
            case TOP :
                inputs[0] = true;
                inputs[1] = true;
            case BOTTOM :
                inputs[1] = true;
                inputs[2] = true;
            case RIGHT :
                inputs[2] = true;
                inputs[3] = true;
            case LEFT :
                inputs[3] = true;
                inputs[4] = true;
        }
        return new Tile(inputs, coord, direction);
    }

    /**
     * @return une tuile en T
     * @param coord et direction de la tuile
     */
    public Tile createTileT(int[] coord, Direction direction) {
        boolean[] inputs = new boolean[]{true, true, true, true};
        switch (direction) {
            case TOP:
                inputs[3] = false;
            case BOTTOM:
                inputs[0] = false;
            case RIGHT:
                inputs[1] = false;
            case LEFT:
                inputs[2] = false;
        }
        return new Tile(inputs, coord, direction);
    }
}
