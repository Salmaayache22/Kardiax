package org.example.demo.Enum;

public enum InfarctionStadium2 {
    UNKNOWN(0),
    STADIUM_I(1),
    STADIUM_II(2),
    STADIUM_III(3);

    private final int value;

    InfarctionStadium2(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static InfarctionStadium2 fromValue(int value) {
        for (InfarctionStadium2 s : values()) {
            if (s.value == value) return s;
        }
        return UNKNOWN;
    }
}
