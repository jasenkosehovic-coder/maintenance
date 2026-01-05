package com.itteam.camo.controller;

import com.itteam.camo.dto.AircraftOptionDTO;
import com.itteam.camo.service.AircraftService;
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

  private final AircraftService aircraftService;

  public AircraftController(AircraftService aircraftService) {
      this.aircraftService = aircraftService;
  }

  @GetMapping
  public ResponseEntity<List<AircraftOptionDTO>> getActiveAircraft() {
    LOG.debug("AircraftController::getActiveAircraft:entry");
    List<AircraftOptionDTO> aircraftOptions = aircraftService.findActiveAircraft();

    return ResponseEntity.ok(aircraftOptions);
  }
}
