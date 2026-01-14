package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PositionResponseDTO {

  private Integer positionId;
  private String name;
  private String description;
  private String ata;
  private Integer aircraftId;
  private LocalDateTime sysCreatedDate;
  private Boolean active;
}
