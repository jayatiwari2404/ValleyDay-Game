package de.tum.cit.aet.valleyday.map;

/**
 * Enumeration of all tile types that can be placed on the game map.
 * Each tile type has a unique integer value that corresponds to IDs in the map file.
 * This enum is used to parse map data and determine which game objects to create.
 */
public enum TileType {
    FENCE(0),
    DEBRIS(1),
    ENTRANCE(2),
    WILDLIFE_VISITOR(3),
    EXIT(4),
    FERTILIZER(5),
    WATERING_CAN(6),
    SHOVEL(7);

    private final int value;

    TileType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }


    /**
     * Converts an integer value to its corresponding TileType.
     * Used when parsing map files to determine which type of object to create.
     * 
     * @param v The integer value to convert.
     * @return The corresponding TileType, or null if the value is not recognized.
     */
    public static TileType fromValue(int v) {
        for (TileType type: values()) {
            if (type.getValue() == v) {
                return type;
            }
        }
        //throw new IllegalArgumentException("Value out of range(0-7): " + v);
        return null;
    }


    
}
