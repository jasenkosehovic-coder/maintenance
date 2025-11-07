package com.itteam.camo.util;

import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.constants.FileTypeEnum;
import com.itteam.camo.exception.ReportExportException;
import com.lowagie.text.Document;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfImportedPage;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.commons.lang3.SystemUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class MergePdfFiles {
    private static final Logger LOG = LoggerFactory.getLogger(MergePdfFiles.class);

    private MergePdfFiles() {
        throw new IllegalStateException("Utility class");
    }

    public static void joinPdfFiles(List<File> files, OutputStream outputFile) {
        try {
            Document document = new Document();
            PdfWriter pdfWriter = PdfWriter.getInstance(document, outputFile);
            document.open();
            PdfContentByte cb = pdfWriter.getDirectContent();
            Iterator<File> iterator = files.iterator();

            while (iterator.hasNext()) {
                File file = iterator.next();
                FileInputStream fis = new FileInputStream(file);
                PdfReader pdfReader = new PdfReader(fis);
                int pageOfCurrentReaderPDF = 0;

                while (pageOfCurrentReaderPDF < pdfReader.getNumberOfPages()) {
                    ++pageOfCurrentReaderPDF;
                    document.setPageSize(pdfReader.getPageSize(pageOfCurrentReaderPDF));
                    document.newPage();
                    PdfImportedPage page = pdfWriter.getImportedPage(pdfReader, pageOfCurrentReaderPDF);
                    cb.addTemplate(page, 0.0F, 0.0F);
                }
                pdfReader.close();
                fis.close();
            }
            outputFile.flush();
            document.close();
            pdfWriter.close();
            outputFile.close();

        } catch (Exception e) {
            LOG.error("ExcelToPdfConverter::generatePdfFromExcel with reason: {}", e.getMessage());
            LOG.debug("Stack trace for generatePdfFromExcel: %s", e);
            throw new ReportExportException(MessageUtil.getMessage(ConstMsgId.EXPORT_REPORT_ERROR));
        }
    }

    public static ByteArrayInputStream joinPdfFilesIs(List<FileInputStream> files) {
        try {
            Document document = new Document();
            ByteArrayOutputStream outputFile = new ByteArrayOutputStream();
            PdfWriter pdfWriter = PdfWriter.getInstance(document, outputFile);
            document.open();
            PdfContentByte cb = pdfWriter.getDirectContent();
            Iterator<FileInputStream> iterator = files.iterator();

            while (iterator.hasNext()) {
                PdfReader pdfReader = new PdfReader(iterator.next());
                int pageOfCurrentReaderPDF = 0;

                while (pageOfCurrentReaderPDF < pdfReader.getNumberOfPages()) {
                    ++pageOfCurrentReaderPDF;
                    document.setPageSize(pdfReader.getPageSize(pageOfCurrentReaderPDF));
                    document.newPage();
                    PdfImportedPage page = pdfWriter.getImportedPage(pdfReader, pageOfCurrentReaderPDF);
                    cb.addTemplate(page, 0.0F, 0.0F);
                }
                pdfReader.close();
            }
            outputFile.flush();
            document.close();
            pdfWriter.close();
            outputFile.close();
            return new ByteArrayInputStream(outputFile.toByteArray());
        } catch (Exception e) {
            LOG.error("ExcelToPdfConverter::generatePdfFromExcel with reason: {}", e.getMessage());
            LOG.debug("Stack trace for generatePdfFromExcel: %s", e);
            throw new ReportExportException(MessageUtil.getMessage(ConstMsgId.EXPORT_REPORT_ERROR));
        }
    }

    @SuppressWarnings("java:S5443")
    public static File convertByteArrayInputStreamToFile(ByteArrayInputStream byteArrayInputStream) throws IOException {
        File tempFile;
        if (SystemUtils.IS_OS_UNIX) {
            // Kreiramo privremeni direktorijum sa restriktivnim dozvolama
            Path tempDir = Files.createTempDirectory("app_tmp_dir_",
                    PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
            // Kreiramo privremeni fajl unutar privatnog direktorijuma
            FileAttribute<Set<PosixFilePermission>> attr =
                    PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
            tempFile = Files.createTempFile(tempDir, "tmp_", FileTypeEnum.PDF.getExtension(), attr).toFile();
            tempFile.deleteOnExit();
        } else {
            // Kreiramo privremeni direktorijum, Windows daje prava trenutnom korisniku
            Path tempDir = Files.createTempDirectory("app_tmp_dir_");
            tempFile = Files.createTempFile(tempDir, "tmp_", FileTypeEnum.PDF.getExtension()).toFile();
            if (!tempFile.setReadable(true, true))
                LOG.warn("File {} is not readable", tempFile.getAbsolutePath());
            if (!tempFile.setWritable(true, true))
                LOG.warn("File {} is not writable", tempFile.getAbsolutePath());
            if (tempFile.setExecutable(false, true))
                LOG.warn("File {} is not executable", tempFile.getAbsolutePath());
            tempFile.deleteOnExit();
            tempDir.toFile().deleteOnExit();
        }

        try (FileOutputStream fileOutputStream = new FileOutputStream(tempFile)) {
            byteArrayInputStream.transferTo(fileOutputStream);
        }
        return tempFile;
    }
}
