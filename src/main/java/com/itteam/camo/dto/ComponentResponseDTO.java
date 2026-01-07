package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComponentResponseDTO {

  private Integer componentId;
  private String partNumber;
  private String positionNumber;
  private String serialNumber;
  private String makeName;
  private String modelName;
  private String parentPartNumber;
  private String parentSerialNumber;
  private LocalDate manufacturingDate;
  private String name;
  private Integer totalCycles;
  private String totalHours;
  private Integer installCycles;
  private LocalDate installDate;
  private String installHours;
  private String sysCreatedBy;
  private String sysModifiedBy;
  private Boolean active;
  private String status;
  private Integer maxCycles;
  private LocalDate maxDate;
  private String maxHours;
  private String ata;
}
