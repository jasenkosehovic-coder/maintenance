package com.itteam.camo.domain;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseFactory {

  private ResponseFactory() {
    throw new UnsupportedOperationException();
  }
  public static <T> ResponseEntity getResponse(T response, HttpStatus statusCode) {

    return new ResponseEntity<UnifiedResponse<T>>(UnifiedResponse.<T>builder()
        .isSuccesefull(statusCode.is2xxSuccessful())
        .response(response)
        .build(), statusCode);
  }
}
