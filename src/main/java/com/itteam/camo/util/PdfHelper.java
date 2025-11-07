package com.itteam.camo.util;

import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.constants.FileTypeEnum;
import com.itteam.camo.exception.BadRequestException;
import org.springframework.web.multipart.MultipartFile;

public class PdfHelper {

    private PdfHelper() {
        throw new UnsupportedOperationException();
    }

    public static boolean hasPdfFormat(MultipartFile file) {
        return FileTypeEnum.Constants.PDF_VALUE.equalsIgnoreCase(file.getContentType());
    }

    public static boolean isPdfFileExtension(MultipartFile file) {
        String fileName = file.getOriginalFilename();
        return fileName != null && (fileName.toLowerCase().endsWith(FileTypeEnum.PDF.getExtension()));
    }

    public static void validatePdfFiles(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.VALID_PDF_FILE));
        }
        if (!PdfHelper.isPdfFileExtension(file)) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.VALID_PDF_FILE));
        }
        if (!PdfHelper.hasPdfFormat(file)) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.VALID_PDF_FORMAT));
        }
        if (file.getSize() <= 1000) {
            throw new BadRequestException(MessageUtil.getMessage(ConstMsgId.FILE_SIZE_ERROR_SMALL));
        }
    }

}
