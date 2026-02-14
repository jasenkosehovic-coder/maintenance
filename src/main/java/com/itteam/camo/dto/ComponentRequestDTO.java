package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComponentRequestDTO {

  private Integer partId;
  private Integer positionId;
  private Integer aircraftId;
  private String partNumber;
  private String serialNumber;
  private String makeName;
  private String modelName;
  private String name;
  private String parentPartNumber;
  private String parentSerialNumber;
  private LocalDate manufacturingDate;
  private LocalDate installDate;
  private Integer installCycles;
  private String installHours;
  private Integer csn;
  private String tsn;
  private Integer csi;
  private String tsi;
  private Integer cso;
  private String tso;
  private Boolean active;
  private String status;
  private Integer limitCycles;
  private LocalDate limitDate;
  private String limitHours;
  private String ata;
  private String replaceComponentSerial;
  private String group;
}
