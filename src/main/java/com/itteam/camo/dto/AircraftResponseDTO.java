package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AircraftResponseDTO {

  private Integer aircraftId;
  private String makeName;
  private String modelName;
  private String registration;
  private String serial;
  private String aircraftStatus;
  private String ampReference;
  private LocalDate manufactureDate;
  private Double mtowKg;
  private Integer totalCycles;
  private String totalHours;
  private LocalDate phaseInDate;
  private Integer phaseInCycles;
  private String phaseInHours;
  private Integer dsgCycles;
  private String dsgHours;
  private Integer cautionCycles;
  private String cautionHours;
  private Integer cautionDays;
  private Integer companyId;
  private Boolean active;
  private Boolean defaultAircraft;
}
