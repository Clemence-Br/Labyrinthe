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
            case TOP, BOTTOM:
                inputs[0] = true;
                inputs[2] = true;
                break;
            case RIGHT, LEFT:
                inputs[1] = true;
                inputs[3] = true;
                break;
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
                break;
            case BOTTOM :
                inputs[1] = true;
                inputs[2] = true;
                break;
            case RIGHT :
                inputs[2] = true;
                inputs[3] = true;
                break;
            case LEFT :
                inputs[3] = true;
                inputs[0] = true;
                break;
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
                inputs[2] = false;
                break;
            case BOTTOM:
                inputs[0] = false;
                break;
            case RIGHT:
                inputs[3] = false;
                break;
            case LEFT:
                inputs[1] = false;
                break;
        }
        return new Tile(inputs, coord, direction);
    }
}
