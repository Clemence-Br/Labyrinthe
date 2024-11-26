package model;

public class PlayerFactory {
    public PlayerFactory(){}

    public Player createPlayerLeftUp(){return new Player(new int[]{0, 7});}

    public Player createPlayerLeftDown(){return new Player(new int[]{0, 0});}

    public Player createPlayerRightUp(){return new Player(new int[]{7, 7});}

    public Player createPlayerRightDown(){return new Player(new int[]{7, 0});}
}
