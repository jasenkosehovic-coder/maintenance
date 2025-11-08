package com.itteam.camo.constants;

public class Const {

    private Const() {
        throw new IllegalStateException("Utility class");
    }

    public static final String[] TYPE_EXCEL =
            {"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/vnd.ms-excel"};
    public static final String FE = "FE";
    public static final String BE = "BE";
    public static final String DATE_FORMAT = "dd.MM.yyyy";
    public static final String DATE_FORMAT_2 = "dd.MM.yyyy.";
    public static final String DATE_FORMAT_3 = "dd.MM.";
    public static final String DATE_FORMAT_4 = "yyyyMMdd";
    public static final String DATE_FORMAT_HH_MM = "dd.MM.yyyy. HH:mm";
    public static final String DATE_FORMAT_HH_MM_SS = "dd.MM.yyyy. HH:mm:ss";
    public static final String NOT_FOUND = "Traženi resurs ne postoji.";
    public static final String NO_CONTENT = "Traženi podatak ne postoji.";
    public static final String TIMESTAMP = " ~ time(ms): ";
    public static final String UNKNOWN = "NEPOZNAT";

    public static final String DATE_FORMAT_YYYY_MM_DD = "yyyy-MM-dd";

    //tipovi grešaka
    public static final String WARNING = "Upozorenje";
    public static final String ERROR = "Greška";
    public static final String IZUZETAK = "Obrazložiti razlog prihvaćanja podatka";

}