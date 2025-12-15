package com.itteam.camo.util;

import com.itteam.camo.constants.Const;
import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.constants.FileTypeEnum;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.FileUploadException;
import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

public class ExcelHelper {
    private static final Logger LOG = LoggerFactory.getLogger(ExcelHelper.class);

    private ExcelHelper() {
        throw new UnsupportedOperationException();
    }

    public static boolean hasExcelFormat(MultipartFile file) {
        return Arrays.asList(Const.TYPE_EXCEL).contains(file.getContentType());
    }

    public static boolean isExcelFileExtension(MultipartFile file) {
        String fileName = file.getOriginalFilename();
        if (fileName == null)
            return false;
        fileName = fileName.toLowerCase();
        return fileName.endsWith(FileTypeEnum.EXCEL_XLS.getExtension().toLowerCase()) ||
                fileName.endsWith(FileTypeEnum.EXCEL_XLSX.getExtension().toLowerCase());
    }

    public static void validateExcelFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.VALID_EXCEL_FORMAT));
        }

        if (!ExcelHelper.isExcelFileExtension(file)) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.VALID_EXCEL_FILE));
        }

        if (!ExcelHelper.hasExcelFormat(file)) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.VALID_EXCEL_FORMAT));
        }

        if (file.getSize() <= 1000) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.FILE_SIZE_ERROR_SMALL));
        }
    }

    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = new HashSet<>();
        return t -> seen.add(keyExtractor.apply(t));
    }

    public static String addPrefixZeroToInt(Integer number, Integer targetLength) {
        if (number == null || number == 0) {
            return "";
        }
        StringBuilder n = new StringBuilder(String.valueOf(number));
        if (n.length() == targetLength) {
            return n.toString();
        } else {
            for (int i = n.length(); i < targetLength; i++) {
                n.insert(0, "0");
            }
        }
        return n.toString();
    }

    public static String addPrefixZeroToBigDecimal(BigDecimal number, Integer targetLength) {
        if (number == null || number.compareTo(BigDecimal.ZERO) == 0) {
            return "";
        }
        StringBuilder n = new StringBuilder(number.stripTrailingZeros().toPlainString());
        if (n.length() == targetLength) {
            return n.toString();
        } else {
            for (int i = n.length(); i < targetLength; i++) {
                n.insert(0, "0");
            }
        }
        return n.toString();
    }

    public static String formatControlNumber(String number) {
        if (number == null || number.isEmpty()) {
            return "";
        }
        String numberString = number;

        if (!numberString.contains(".")) {
            String formattedNumber = insertDots(numberString);
            if (formattedNumber.startsWith("-") && formattedNumber.length() > 1 && formattedNumber.charAt(1) == '.') {
                formattedNumber = "-" + formattedNumber.substring(2);
            }
            return formattedNumber;
        }

        String[] parts = numberString.split("\\.");
        String integerPart = parts[0];
        String decimalPart = parts.length > 1 ? "," + parts[1] : "";

        String formattedInteger = insertDots(integerPart);

        return formattedInteger + decimalPart;
    }

    private static String insertDots(String numberString) {
        StringBuilder formattedNumber = new StringBuilder();
        int length = numberString.length();
        int dotPosition = length % 3;

        if (dotPosition == 0)
            dotPosition = 3;

        for (int i = 0; i < length; i++) {
            formattedNumber.append(numberString.charAt(i));
            if (i + 1 == dotPosition && i != length - 1) {
                formattedNumber.append('.');
                dotPosition += 3;
            }
        }

        return formattedNumber.toString();
    }

    public static LocalDate covertAnyDateFormatToLocalDate(String date) {
        String[] parts;
        if (date.contains("-")) {
            parts = date.split("-");
        } else if (date.contains(".")) {
            parts = date.split("\\.");
        } else if (date.contains("/")) {
            parts = date.split("/");
        } else {
            return LocalDate.parse(date, java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
        }
        if (parts[0].length() > 3) { // swap if parts[0] is year
            String temp = parts[0];
            parts[0] = parts[2];
            parts[2] = temp;
        }
        String day = String.valueOf(Integer.parseInt(parts[0]));
        String month = String.valueOf(Integer.parseInt(parts[1]));
        String year = String.valueOf(Integer.parseInt(parts[2]));
        if (Integer.parseInt(day) < 10) {
            day = "0" + day;
        }
        if (Integer.parseInt(month) < 10) {
            month = "0" + month;
        }
        if (Integer.parseInt(day) > 31 || Integer.parseInt(month) > 12) {
            LOG.error("ExcelHelper::covertAnyDateFormatToLocalDate:Date format is not valid");
            return null;
        }
        String res = year + month + day;
        LocalDate ret = LocalDate.parse(res, java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
        return ret;
    }

    public static Iterator<Row> getRowsBySheet(InputStream excelIs, String sheetName) {
        Iterator<Row> rowIterator;
        Workbook workbook = checkWorkbookType(excelIs);
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            LOG.error("DocumentService::processExcel:HiddenSheetNotFound {} {}", Const.TIMESTAMP, System.currentTimeMillis());
            throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.EXCEL_DATA_ERROR), MessageUtil.getMsgListBySifPoruke(ConstMsgId.EXCEL_DATA_ERROR));
        }
        rowIterator = sheet.iterator();
        // Skip the header row
        if (rowIterator.hasNext()) {
            rowIterator.next();
        }
        return rowIterator;
    }

    public static Workbook checkWorkbookType(InputStream excelIs) {
        Workbook workbook;
        byte[] fileBytes = null;
        try {
            if (excelIs == null)
                throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.VALID_EXCEL_FORMAT), MessageUtil.getMsgListBySifPoruke(ConstMsgId.EXCEL_DATA_ERROR));

            fileBytes = IOUtils.toByteArray(excelIs);
            workbook = new XSSFWorkbook(new ByteArrayInputStream(fileBytes));
        } catch (Exception e) {
            try {
                if (fileBytes == null)
                    throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.VALID_EXCEL_FORMAT), MessageUtil.getMsgListBySifPoruke(ConstMsgId.EXCEL_DATA_ERROR));

                workbook = new HSSFWorkbook(new ByteArrayInputStream(fileBytes));
            } catch (Exception ex) {
                LOG.debug("Unable to determine the Excel file format.", ex);
                LOG.error("DocumentService::processExcel:ExcelFormatNotValid {} {}", Const.TIMESTAMP, System.currentTimeMillis());
                throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.VALID_EXCEL_FORMAT), MessageUtil.getMsgListBySifPoruke(ConstMsgId.EXCEL_DATA_ERROR));
            }
        }
        return workbook;
    }
}
