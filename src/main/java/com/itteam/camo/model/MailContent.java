package com.itteam.camo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MailContent {
  private String message;
  private String signature;
  private String company;
  private String contact;
}
