package com.itteam.camo.util;

import com.itteam.camo.constants.Const;
import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.constants.FileSizeEnum;
import com.itteam.camo.constants.FileTypeEnum;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.ConversionException;
import com.itteam.camo.exception.FileUploadException;
import com.itteam.camo.exception.NoContentFoundException;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Blob;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Base64;
import javax.sql.rowset.serial.SerialBlob;

public class FileHelper {

    private FileHelper() {
        throw new IllegalStateException("Utility class");
    }

    private static final Logger LOG = LoggerFactory.getLogger(FileHelper.class);
    public static final short PDF_DIR_STATUS_UNUSED = 0;
    public static final short PDF_DIR_STATUS_USED = 2;
    public static final short PDF_DIR_STATUS_ACTIVE = 1;
    public static final String E_FILE_SYSTEM = "e:\\rgfi";
    public static final int MAX_LENGTH = 200;


    public static String getCurrentDateFolder() {
        SimpleDateFormat dateFormat = new SimpleDateFormat(Const.DATE_FORMAT_YYYY_MM_DD);
        return dateFormat.format(new Date());
    }

    public static void createDirectoryIfNotExists(String directoryPath) {
        Path directory = Paths.get(directoryPath);

        if (!Files.exists(directory)) {
            try {
                Files.createDirectories(directory);
            } catch (Exception e) {
                LOG.error("FileHelper::createDirectoryIfNotExists", e);
                throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.BAD_DIRECTORY_CREATION));
            }
        }
    }

    public static void checkDirectoryIfExists(String directoryPath) {
        Path directory = Paths.get(directoryPath);
        if (!Files.exists(directory)) {
            LOG.error("FileHelper::checkDirectoryIfExists:DirectoryNotFound {} ", directoryPath);
            throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.DIRECTORY_NOT_FOUND));
        }
    }

    public static int countFiles(String dirPath) {
        File rootDir = new File(dirPath);
        if (!rootDir.isDirectory()) {
            LOG.error("FileHelper::countFiles:DirectoryNotFound {}", dirPath);
            throw new NoContentFoundException(MessageUtil.getMessage(ConstMsgId.DIRECTORY_NOT_FOUND));
        }
        File[] files = rootDir.listFiles();

        if (files == null) {
            LOG.error("FileHelper::countFiles:DirectoryIsNull {}", dirPath);
            throw new NoContentFoundException(MessageUtil.getMessage(ConstMsgId.DIRECTORY_IS_NULL));
        }

        return files.length;
    }

    public static void saveFileToServer(InputStream file, String dirPath, String fileName) {
        File file1 = new File(dirPath, fileName);
        try {
            Files.copy(file, Paths.get(file1.getPath()), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            LOG.error("FileHelper::saveFileToServer", e);
            throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.BAD_FILE_SAVING));
        }
    }

    public static void deleteFileFromServer(String dirPath, String fileName) {
        File file1 = new File(dirPath, fileName);
        try {
            Files.delete(Paths.get(file1.getPath()));
        } catch (IOException e) {
            LOG.error(String.format("%s : %s", MessageUtil.getMessage(ConstMsgId.BAD_FILE_DELETING), file1.getPath()));
            LOG.error("FileHelper::deleteFileFromServer", e);
        }
    }

    public static String handleExcelFileUpload(String fileStorageConfig, InputStream inputStream, String fileName) {
        String dateFolder = FileHelper.getCurrentDateFolder();
        String uploadDir = fileStorageConfig + dateFolder;
        try {
            FileHelper.createDirectoryIfNotExists(uploadDir);
            FileHelper.saveFileToServer(inputStream, uploadDir, fileName);
        } catch (Exception e) {
            LOG.error("FileHelper::handleExcelFileUpload", e);
            throw new FileUploadException(MessageUtil.getMessage(ConstMsgId.BAD_FILE_SAVING));
        }
        return uploadDir;
    }

    public static String replacePath(String urlDir, String replace) {
        return urlDir.replace(E_FILE_SYSTEM, replace).replace('\\', '/');
    }

    public static String getExcelFileContentType(String extension) {
        if (extension.equalsIgnoreCase(FileTypeEnum.EXCEL_XLSX.getExtension())) {
            return FileTypeEnum.Constants.EXCEL_VALUE_EXT_XLSX;
        }
        if (extension.equalsIgnoreCase(FileTypeEnum.EXCEL_XLS.getExtension())) {
            return FileTypeEnum.Constants.EXCEL_VALUE_EXT_XLS;
        }
        return "";
    }

    public static String convertToBase64(byte[] file) {
        if (file == null || file.length == 0)
            return "";
        try {
            return Base64.getEncoder().encodeToString(file);
        } catch (Exception e) {
            LOG.error("FileHelper::convertToBase64 ", e);
            throw new ConversionException(MessageUtil.getMessage(ConstMsgId.ERROR_CONVERSION));
        }
    }

    public static byte[] convertFromBase64(String base64String) {
        if (base64String.isBlank())
            return new byte[0];

        try {
            return Base64.getDecoder().decode(base64String);
        } catch (Exception e) {
            LOG.error("FileHelper::convertFromBase64 ", e);
            throw new ConversionException(MessageUtil.getMessage(ConstMsgId.ERROR_CONVERSION));
        }
    }

    public static InputStream convertToInputStream(String base64String) {
        byte[] decodedBytes = convertFromBase64(base64String);
        if (decodedBytes != null) {
            return new ByteArrayInputStream(decodedBytes);
        } else {
            LOG.error("FileHelper::convertToInputStream {} {}", Const.TIMESTAMP, System.currentTimeMillis());
            throw new ConversionException(MessageUtil.getMessage(ConstMsgId.ERROR_CONVERSION));
        }
    }

    public static Blob convertBase64ToBlob(String base64String) {
        if (base64String.isBlank())
            return null;
        try {
            // Dekodiraj Base64 u byte niz
            byte[] decodedBytes = Base64.getDecoder().decode(base64String);
            // Kreiraj Blob iz byte niza
            return new SerialBlob(decodedBytes);
        } catch (Exception e) {
            LOG.error("FileHelper::convertBase64ToBlob ", e);
            throw new ConversionException(MessageUtil.getMessage(ConstMsgId.ERROR_CONVERSION));
        }
    }

    public static byte[] resourceToByteArray(Resource resource) throws IOException {
        try (InputStream inputStream = resource.getInputStream()) {
            return IOUtils.toByteArray(inputStream);
        }
    }

    public static void validateFileType(MultipartFile file, FileTypeEnum type) {
        if (file.isEmpty()) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.FILE_SIZE_ERROR_SMALL));
        }
        if (!FileHelper.isValidExtension(file, type)) {
            String error = type == FileTypeEnum.ZIP ? MessageUtil.getMessage(ConstMsgId.VALID_ZIP_FILE) : MessageUtil.getMessage(ConstMsgId.VALID_XML_FILE);
            throw new BadRequestException(error);
        }
        if (!FileHelper.hasFormat(file, type)) {
            String error = type == FileTypeEnum.ZIP ? MessageUtil.getMessage(ConstMsgId.VALID_ZIP_FORMAT) : MessageUtil.getMessage(ConstMsgId.VALID_XML_FORMAT);
            throw new BadRequestException(error);
        }
        if (file.getSize() <= 1000) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.FILE_SIZE_ERROR_SMALL));
        }
    }

    private static boolean hasFormat(MultipartFile file, FileTypeEnum type) {
        if (file != null) {
            String contentType = file.getContentType();
            if (contentType != null) {
                return type.getMediaTypeString().equalsIgnoreCase(contentType) ||
                        (contentType.contains("xml") && type == FileTypeEnum.XML) ||
                        (contentType.contains("zip") && type == FileTypeEnum.ZIP);
            }
        }
        return false;
    }

    private static boolean isValidExtension(MultipartFile file, FileTypeEnum type) {
        String fileName = file.getOriginalFilename();
        return fileName != null && (fileName.toLowerCase().endsWith(type.getExtension()));
    }

    public static String getNonExcelFileExtension(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null)
            return "";
        if (originalFilename.toLowerCase().endsWith(FileTypeEnum.PDF.getExtension())) {
            return FileTypeEnum.PDF.getExtension();
        }
        if (originalFilename.toLowerCase().endsWith(FileTypeEnum.XML.getExtension())) {
            return FileTypeEnum.XML.getExtension();
        }
        if (originalFilename.toLowerCase().endsWith(FileTypeEnum.ZIP.getExtension())) {
            return FileTypeEnum.ZIP.getExtension();
        }
        return "";
    }

    public static boolean isFileTooLarge(long size, Integer maxSize) {
        if (maxSize == null) {
            return false;
        }
        return size > maxSize;
    }

    public static String getFileSizeStringFromFileSizeKb(Float fileSize) {
        if (fileSize == null)
            fileSize = 0f;

        if (fileSize >= 1024)
            return String.format("%.2f", fileSize / 1024) + " " + FileSizeEnum.MB.getSizeFormat();
        else
            return String.format("%.2f", fileSize) + " " + FileSizeEnum.KB.getSizeFormat();
    }

    public static String shortenFileName(String fileName) {

        if (fileName == null)
            return null;

        byte[] fullBytes = fileName.getBytes(StandardCharsets.UTF_8);
        if (fullBytes.length <= MAX_LENGTH)
            return fileName;

        LOG.warn("File name to long: {}", fileName);
        int dotIndex = fileName.lastIndexOf('.');
        String namePart;
        String extensionPart;

        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            namePart = fileName.substring(0, dotIndex);
            extensionPart = fileName.substring(dotIndex);
        } else {
            namePart = fileName;
            extensionPart = "";
            LOG.warn("File name no extension: {}", fileName);
        }

        int allowedNameBytes = MAX_LENGTH - extensionPart.getBytes(StandardCharsets.UTF_8).length;
        if (allowedNameBytes <= 0) {
            LOG.warn("Extension to long: {}", extensionPart);
            return fileName.substring(0, MAX_LENGTH);
        }
        StringBuilder shortenedName = new StringBuilder();
        int currentBytes = 0;
        for (int i = 0; i < namePart.length(); i++) {
            char c = namePart.charAt(i);
            byte[] charBytes = String.valueOf(c).getBytes(StandardCharsets.UTF_8);
            if (currentBytes + charBytes.length > allowedNameBytes) break;
            shortenedName.append(c);
            currentBytes += charBytes.length;
        }
        String newName = shortenedName + extensionPart;
        LOG.warn("Shorten File Name: {}", newName);
        LOG.warn("Shortened UTF-8 bytes: {}", newName.getBytes(StandardCharsets.UTF_8).length);
        return newName;
    }

}
