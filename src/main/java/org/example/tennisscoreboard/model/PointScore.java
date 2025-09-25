package org.example.tennisscoreboard.model;

import lombok.Getter;

@Getter
public enum PointScore {
    LOVE(0, "0"),
    FIFTEEN(15, "15"),
    THIRTY(30, "30"),
    FORTY(40, "40"),
    AD(-1, "AD");

    private final int value;
    private final String displayValue;

    PointScore(int value, String displayValue) {
        this.value = value;
        this.displayValue = displayValue;
    }

    public PointScore next() {
        return switch (this) {
            case LOVE -> FIFTEEN;
            case FIFTEEN -> THIRTY;
            case THIRTY -> FORTY;
            case FORTY, AD -> LOVE;
        };
    }

    @Override
    public String toString() {
        return displayValue;
    }
}
