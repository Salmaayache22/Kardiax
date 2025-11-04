package org.example.demo.Enum;

public enum InfarctionStadium1 {
    UNKNOWN(0),
    STADIUM_I(1),
    STADIUM_I_II(2),
    STADIUM_II(3),
    STADIUM_II_III(4),
    STADIUM_III(5);
    private final int value;
    InfarctionStadium1(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }

    public static InfarctionStadium1 fromValue(int value) {
        for (InfarctionStadium1 infarctionStadium1 : values()) {
            if (infarctionStadium1.value == value)
                return infarctionStadium1;
        }
        return UNKNOWN;
    }
}
