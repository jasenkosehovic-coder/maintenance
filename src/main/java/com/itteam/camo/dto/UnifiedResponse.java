package com.itteam.camo.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UnifiedResponse<Response> {
  Response response;
  boolean isSuccesefull = true;
}
