package com.itteam.camo.constants;

public enum FileSizeEnum {
    KB("KB"),
    MB("MB");

    private String sizeFormat;

    public String getSizeFormat() {
        return sizeFormat;
    }

    FileSizeEnum(String sizeFormat) {
        this.sizeFormat = sizeFormat;
    }
}
