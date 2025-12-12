package com.itteam.camo.constants;

import java.util.Arrays;

public enum ErrorType {

    WARNING(2, Const.WARNING),
    ERROR(1, Const.ERROR),
    EXCEPTION(0, Const.EXCEPTION);

    private final int number;
    private final String text;

    ErrorType(int number, String text) {
        this.number = number;
        this.text = text;
    }

    public int getNumber() {
        return number;
    }

    public String getText() {
        return text;
    }

    public static String getTextFromNumber(int number) {
        return Arrays.stream(ErrorType.values())
                .filter(p -> p.getNumber() == number)
                .map(i -> i.getText())
                .findFirst().orElse(Const.UNKNOWN);
    }

}
