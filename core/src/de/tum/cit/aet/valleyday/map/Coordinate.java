package de.tum.cit.aet.valleyday.map;
import java.util.Objects;

/**
 * Represents a discrete grid position on the game map.
 * This class is designed to be used as a key in a HashMap in the class MapLoader.
 * two different instances with the same (x, y) values are treated as the 
 * same location by the Java Collections Framework.
 */
public class Coordinate {
    private int x;
    private int y;

    /**
     * Constructs a Coordinate instance for a specific grid cell.
     * * @param x The column index (typically 0-20 for a 21x21 map).
     * @param y The row index (typically 0-20 for a 21x21 map).
     */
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

    /**
     * Compares this coordinate to another object for equality.
     * Two coordinates are considered equal if they share the same X and Y values and not just the same address.
     * * @param obj The object to compare against this coordinate.
     * @return True if the coordinates represent the same grid cell, false otherwise.
     */
    @Override
    public boolean equals(Object obj){

        // Check if the objects share the same memory address
        if (this == obj) {
            return true;
        }

        // Handle null checks and type safety verification
        if(this == null || obj == null || !(obj instanceof Coordinate)){
            return false;
        }

        //Cast and compare the primitive values 
        //standard null check followed by a cast
        Coordinate coordinate = ((Coordinate) obj);
        // check for coordinate matching
        if(this.getX() == coordinate.getX() && this.getY() == coordinate.getY()){
            return true;
        }

        else{
            return false;
        }
    }

    /**
     * Generates a hash code for the coordinate based on its position.
     * This is required to ensure consistent behavior in HashMaps.
     * * @return A unique hash integer representing this grid position.
     */
    @Override
    public int hashCode(){
        return Objects.hash(x,y);
    }

    /**
     * Provides a string representation of the coordinate for debugging purposes.
     * Useful for when tracking player position.
     * * @return A formatted string in the style (x, y).
     */
    @Override
    public String toString() {
        return "Coordinate(" + "x=" + x + ", y=" + y + ')';
    }
}
