package de.tum.cit.aet.valleyday.map;
import java.util.Objects;

/**
 * Represents a discrete grid position on the game map.
 * This class is designed to be used as a key in a HashMap in the class MapLoader.
 */
public class Coordinate {
    private int x;
    private int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;

    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public boolean equals(Object obj){
        if(this == null || obj == null || !(obj instanceof Coordinate)){
            return false;
        }

        Coordinate coordinate = ((Coordinate) obj);
        if(this.getX() == coordinate.getX() && this.getY() == coordinate.getY()){
            return true;
        }

        else{
            return false;
        }
    }

    @Override
    public int hashCode(){
        return Objects.hash(x,y);
    }
}
