package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PositionRequestDTO {

  private String name;
  private String description;
  private String ata;
  private Integer aircraftId;
  private Boolean active;
}
