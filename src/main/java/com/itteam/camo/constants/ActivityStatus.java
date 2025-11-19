package com.itteam.camo.constants;

public enum ActivityStatus {
    ACTIVE((short) 1),
    INACTIVE((short) 0);
    private final Short number;

    public Short getNumber() {
        return number;
    }

    ActivityStatus(Short number) {
        this.number = number;
    }
}
