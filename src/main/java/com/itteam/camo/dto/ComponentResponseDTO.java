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
  private Integer positionId;
  private String partNumber;
  private String serialNumber;
  private String makeName;
  private String modelName;
  private String parentPartNumber;
  private String parentSerialNumber;
  private LocalDate manufacturingDate;
  private String name;
  private Integer csn;
  private String tsn;
  private Integer csi;
  private String tsi;
  private Integer cso;
  private String tso;
  private Integer installCycles;
  private LocalDate installDate;
  private String installHours;
  private String sysCreatedBy;
  private String sysModifiedBy;
  private Boolean active;
  private String status;
  private Integer limitCycles;
  private LocalDate limitDate;
  private String limitHours;
  private String ata;
  private String replaceComponentSerial;
  private String group;
}
