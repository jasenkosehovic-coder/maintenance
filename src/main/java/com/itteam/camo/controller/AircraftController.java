package com.itteam.camo.controller;

import com.itteam.camo.dto.AircraftOptionDTO;
import com.itteam.camo.entites.Aircraft;
import com.itteam.camo.repositories.AircraftRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/aircraft")
public class AircraftController {

  private static final Logger LOG = LoggerFactory.getLogger(AircraftController.class);

  private final AircraftRepository aircraftRepository;

  public AircraftController(AircraftRepository aircraftRepository) {
    this.aircraftRepository = aircraftRepository;
  }

  @GetMapping
  public ResponseEntity<List<AircraftOptionDTO>> getActiveAircraft() {
    LOG.debug("AircraftController::getActiveAircraft:entry");
    List<AircraftOptionDTO> aircraftOptions = aircraftRepository
        .findAllByActiveTrueOrderByMakeNameAscModelNameAsc()
        .stream()
        .map(this::toOption)
            .toList();
    return ResponseEntity.ok(aircraftOptions);
  }

  private AircraftOptionDTO toOption(Aircraft aircraft) {
    String makeName = aircraft.getMakeName() != null ? aircraft.getMakeName() : "";
    String modelName = aircraft.getModelName() != null ? aircraft.getModelName() : "";
    String name = (makeName + " - " + modelName).trim();
    return new AircraftOptionDTO(aircraft.getAircraftId(), name);
  }
}
