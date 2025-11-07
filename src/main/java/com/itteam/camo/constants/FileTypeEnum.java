package com.itteam.camo.constants;

import java.util.Arrays;

public enum FileTypeEnum {

    PDF(Constants.PDF_VALUE, ".pdf"),
    HTML(Constants.HTML_VALUE, ".html"),
    ZIP(Constants.ZIP_VALUE, ".zip"),
    EXCEL_XLS(Constants.EXCEL_VALUE_XLS, ".xls"),
    EXCEL_XLSX(Constants.EXCEL_VALUE_XLSX, ".xlsx"),
    WORD(Constants.WORD_VALUE, ".doc"),
    TEXT(Constants.TEXT_VALUE, ".rtf"),
    IMAGE(Constants.IMAGE_VALUE, ".jpeg"),
    XML(Constants.XML_VALUE, ".xml"),
    EMAIL(Constants.EMAIL_VALUE, ".mail"),
    UNKNOWN("", "");

    private final String mediaTypeString;
    private final String extension;

    public String getExtension() {
        return extension;
    }

    public String getMediaTypeString() {
        return mediaTypeString;
    }

    FileTypeEnum(final String mediaTypeString, final String extension) {
        this.mediaTypeString = mediaTypeString;
        this.extension = extension;
    }

    public static class Constants {
        private Constants() {
        }

        public static final String TEXT_VALUE = "text/plain";
        public static final String IMAGE_VALUE = "image/jpeg";
        public static final String XML_VALUE = "application/xml";
        public static final String XML_TEXT_VALUE = "text/xml";
        public static final String WORD_VALUE = "application/msword";
        public static final String PDF_VALUE = "application/pdf";
        public static final String HTML_VALUE = "text/html";
        public static final String ZIP_VALUE = "application/x-zip-compressed";
        public static final String EXCEL_VALUE_EXT_XLS = "application/xls";
        public static final String EXCEL_VALUE_XLS = "application/vnd.ms-excel";
        public static final String EXCEL_VALUE_EXT_XLSX = "application/xlsx";
        public static final String EXCEL_VALUE_XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
        public static final String EMAIL_VALUE = "message/rfc822";
    }

    public static FileTypeEnum getEnumFromMediaType(final String mediaType) {
        return Arrays.stream(FileTypeEnum.values())
                .filter(fileTypeEnum1 -> fileTypeEnum1.mediaTypeString.equals(mediaType))
                .findFirst().orElse(UNKNOWN);
    }

    public static String getFileExtension(String fileName) {
        return fileName.contains(".") ? fileName.substring(fileName.lastIndexOf('.')) : "";
    }

    public static String getMediaTypeByFileName(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }

        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();

        switch (extension) {
            case "txt":
                return Constants.TEXT_VALUE;
            case "jpeg":
            case "jpg":
                return Constants.IMAGE_VALUE;
            case "xml":
                return Constants.XML_VALUE;
            case "doc":
                return Constants.WORD_VALUE;
            case "pdf":
                return Constants.PDF_VALUE;
            case "html":
                return Constants.HTML_VALUE;
            case "zip":
                return Constants.ZIP_VALUE;
            case "xls":
                return Constants.EXCEL_VALUE_XLS;
            case "xlsx":
                return Constants.EXCEL_VALUE_XLSX;
            case "eml":
                return Constants.EMAIL_VALUE;
            default:
                return "application/octet-stream";
        }
    }

}