package com.itteam.camo.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@Data
@Builder
public class ErrorResponse {
  private LocalDateTime timeStamp;
  private int  status;
  private String error;
  private String trace;
  private List<String> messages;
  private String path;
  private String exception;
}