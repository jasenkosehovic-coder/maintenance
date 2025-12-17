package com.itteam.camo.dto;

import java.util.List;

public record AtlPayloadRequest(
    String atlNumber,
    String flightNumber,
    String flightDate,
    String departure,
    String arrival,
    String startEngine,
    String stopEngine,
    String blockTime,
    String takeOff,
    String land,
    String flightTime,
    Double loadCargoKg,
    Integer loadPassengers,
    Double addFuelKg,
    Double fuelTakeOff,
    Double fuelLand,
    String flightType,
    String note,
    Crew crew,
    DeIcing deIcing,
    OilService oilService,
    Defect defect,
    Mel mel,
    Cdl cdl,
    Srm srm,
    Amm amm
) {

  public record Crew(
      String captain,
      String pilot,
      String observer,
      String other
  ) { }

  public record DeIcing(
      Boolean enabled,
      String fluidType,
      String startTime,
      String endTime
  ) { }

  public record OilService(
      Boolean enabled,
      Double hydraulicOilAddedQt,
      List<EngineOil> engineOil
  ) {
    public record EngineOil(
        String engineId,
        Double quantity
    ) { }
  }

  public record Defect(
      Boolean enabled,
      String ataChapter,
      String defectNotes,
      CorrectiveAction correctiveAction
  ) {
    public record CorrectiveAction(
        String notes,
        String reference,
        String componentId,
        String oldSerial,
        String newSerial
    ) { }
  }

  public record Mel(
      Boolean enabled,
      String category,
      Integer catACy,
      String catATime,
      Integer catADays,
      String catBDueDate
  ) { }

  public record Cdl(
      Boolean enabled,
      String note,
      Integer cy,
      String time,
      Integer days
  ) { }

  public record Srm(
      Boolean enabled,
      String note
  ) { }

  public record Amm(
      Boolean enabled,
      String note
  ) { }
}
