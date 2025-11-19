package com.itteam.camo.model;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NotificationEmail {
    private String sendFrom;
    private String subject;
    private String[] recipient;
    private String body;
    @Nullable
    private String attachmentName;
    @Nullable
    private File attachmentFile;
}