package com.itteam.camo.util;

import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class FileHashGenerator {
    private FileHashGenerator() {
        throw new IllegalStateException("Utility class");
    }

    @SuppressWarnings("java:S4790")
    public static String generateHash(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        MessageDigest digest = MessageDigest.getInstance("SHA-1");
        byte[] buffer = new byte[10485760];
        int bytesRead;

        try (DigestInputStream digestInputStream = new DigestInputStream(inputStream, digest)) {
            while ((bytesRead = digestInputStream.read(buffer)) != -1) {
                // Reading the stream to compute the digest, no further processing needed.
            }
        }

        byte[] hash = digest.digest();

        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}