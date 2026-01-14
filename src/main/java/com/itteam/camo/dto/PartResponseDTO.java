package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PartResponseDTO {

  private Integer partId;
  private String name;
  private String description;
  private String makeName;
  private String modelName;
  private Integer aircraftId;
  private LocalDateTime sysCreatedDate;
  private Boolean active;
}
