package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PartRequestDTO {

  private String name;
  private String description;
  private String makeName;
  private String modelName;
  private Integer aircraftId;
  private Boolean active;
}
