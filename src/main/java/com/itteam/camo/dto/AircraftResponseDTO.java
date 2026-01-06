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
  private String ammReference;
  private LocalDate manufactureDate;
  private String mpdReference;
  private Double mtowKg;
  private Integer totalCycles;
  private String totalHours;
  private LocalDate installDate;
  private Integer installCycles;
  private String installHours;
  private Integer cautionCycles;
  private String cautionHours;
  private LocalDate cautionDate;
  private Integer companyId;
  private Boolean active;
  private Boolean defaultAircraft;
}
