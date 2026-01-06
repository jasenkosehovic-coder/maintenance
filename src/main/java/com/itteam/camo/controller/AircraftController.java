package com.itteam.camo.controller;

import com.itteam.camo.dto.AircraftOptionDTO;
import com.itteam.camo.dto.AircraftRequestDTO;
import com.itteam.camo.dto.AircraftResponseDTO;
import com.itteam.camo.service.AircraftService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

  @GetMapping("/user/{userId}")
  public ResponseEntity<List<AircraftResponseDTO>> getActiveAircraftByUser(@PathVariable Integer userId) {
    LOG.debug("AircraftController::getActiveAircraftByUser userId={}", userId);
    List<AircraftResponseDTO> aircrafts = aircraftService.findActiveAircraftByUserId(userId);
    return ResponseEntity.ok(aircrafts);
  }

  @PostMapping("/user/{userId}")
  public ResponseEntity<AircraftResponseDTO> createAircraft(
      @PathVariable Integer userId,
      @RequestBody AircraftRequestDTO request) {
    LOG.debug("AircraftController::createAircraft userId={}", userId);
    AircraftResponseDTO saved = aircraftService.createAircraftForUser(userId, request);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
  }

  @PutMapping("/user/{userId}/{aircraftId}")
  public ResponseEntity<AircraftResponseDTO> updateAircraft(
      @PathVariable Integer userId,
      @PathVariable Integer aircraftId,
      @RequestBody AircraftRequestDTO request) {
    LOG.debug("AircraftController::updateAircraft userId={} aircraftId={}", userId, aircraftId);
    AircraftResponseDTO saved = aircraftService.updateAircraftForUser(userId, aircraftId, request);
    return ResponseEntity.ok(saved);
  }

  @DeleteMapping("/user/{userId}/{aircraftId}")
  public ResponseEntity<Void> deleteAircraft(
      @PathVariable Integer userId,
      @PathVariable Integer aircraftId) {
    LOG.debug("AircraftController::deleteAircraft userId={} aircraftId={}", userId, aircraftId);
    aircraftService.deleteAircraftForUser(userId, aircraftId);
    return ResponseEntity.noContent().build();
  }
}
