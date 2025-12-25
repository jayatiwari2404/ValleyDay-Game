package de.tum.cit.aet.valleyday.map;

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
