package de.tum.cit.aet.valleyday.map;

/**
 * Enumeration of all tile types that can be placed on the game map.
 * Each tile type has a unique integer value that corresponds to IDs in the map file.
 * This enum is used to parse map data and determine which game objects to create.
 * 
 */
public enum TileType {
    /** Static boundary that blocks movement. Mapping ID: 0. */
    FENCE(0),

    /** Interactable obstacle that may contain hidden items. Mapping ID: 1. */
    DEBRIS(1),

    /** Designates the player's starting coordinate. Mapping ID: 2. */
    ENTRANCE(2),

    /** Autonomous entity that moves and interacts with crops. Mapping ID: 3. */
    WILDLIFE_VISITOR(3),

    /** The objective tile required to finish the level. Mapping ID: 4. */
    EXIT(4),

    /** Growth booster for agricultural plots. Mapping ID: 5. */
    FERTILIZER(5),
    
    /** Utility item to restore rotten and reset mature crop rot timers. Mapping ID: 6. */
    WATERING_CAN(6),

    /** Permanent upgrade to clearing speed and obstacle destruction. Mapping ID: 7. */
    SHOVEL(7);

    /** The raw integer value read from the .properties map file. */
    private final int value;

    /**
     * Internal constructor for TileType constants.
     * @param value The numerical ID for the tile.
     */
    TileType(int value) {
        this.value = value;
    }

    /**
     * Retrieves the integer ID associated with the specific enum constant.
     * @return The integer value used in map files.
     */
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
        /**
         * 
         * Iterates through the predefined values to find a match.
         * Using a for-each loop here ensures O(N) lookup complexity.
         */
        for (TileType type: values()) {
            if (type.getValue() == v) {
                return type;
            }
        }
        /** throw new IllegalArgumentException("Value out of range(0-7): " + v);
         *prevents the entire map loading process from crash due a single invalid 
         *character
        */
        return null;
    }


    
}
