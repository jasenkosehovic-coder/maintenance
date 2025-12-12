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
    public static final String NOT_FOUND = "Resource not found.";
    public static final String NO_CONTENT = "No content data.";
    public static final String TIMESTAMP = " ~ time(ms): ";
    public static final String UNKNOWN = "UNKNOWN";

    public static final String DATE_FORMAT_YYYY_MM_DD = "yyyy-MM-dd";

    //tipovi grešaka
    public static final String WARNING = "Warning";
    public static final String ERROR = "Error";
    public static final String EXCEPTION = "Exception";

    //placeholders for user messages
    public static final String USER_NAME = "USER_NAME";
    public static final String FIRST_NAME = "FIRST_NAME";
    public static final String LAST_NAME = "OIB_SUBJ";
    public static final String USER_ID = "MBS_SUBJ";

}