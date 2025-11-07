package com.itteam.camo.domain;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UnifiedResponse<Response> {
  Response response;
  boolean isSuccesefull = true;
}
