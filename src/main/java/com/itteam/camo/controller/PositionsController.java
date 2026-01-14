package com.itteam.camo.controller;

import com.itteam.camo.dto.PositionOptionDTO;
import com.itteam.camo.dto.PositionRequestDTO;
import com.itteam.camo.dto.PositionResponseDTO;
import com.itteam.camo.service.PositionService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/positions")
public class PositionsController {

  private static final Logger LOG = LoggerFactory.getLogger(PositionsController.class);

  private final PositionService positionService;

  public PositionsController(PositionService positionService) {
    this.positionService = positionService;
  }

  @GetMapping
  public ResponseEntity<List<PositionResponseDTO>> getPositions(@RequestParam(required = false) Integer aircraftId) {
    LOG.debug("PositionsController::getPositions:entry aircraftId={}", aircraftId);
    List<PositionResponseDTO> positions = positionService.findPositions(aircraftId);
    return ResponseEntity.ok(positions);
  }

  @GetMapping("/options")
  public ResponseEntity<List<PositionOptionDTO>> getPositionsOptions(@RequestParam(required = false) Integer aircraftId) {
    LOG.debug("PositionsController::getPositionsOptions:entry aircraftId={}", aircraftId);
    List<PositionOptionDTO> positions = positionService.findPositionOptions(aircraftId);
    return ResponseEntity.ok(positions);
  }

  @PostMapping
  public ResponseEntity<PositionResponseDTO> createPosition(@RequestBody PositionRequestDTO request) {
    LOG.debug("PositionsController::createPosition");
    PositionResponseDTO saved = positionService.createPosition(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
  }

  @PutMapping("/{positionId}")
  public ResponseEntity<PositionResponseDTO> updatePosition(
      @PathVariable Integer positionId,
      @RequestBody PositionRequestDTO request) {
    LOG.debug("PositionsController::updatePosition positionId={}", positionId);
    PositionResponseDTO saved = positionService.updatePosition(positionId, request);
    return ResponseEntity.ok(saved);
  }

  @DeleteMapping("/{positionId}")
  public ResponseEntity<Void> deletePosition(@PathVariable Integer positionId) {
    LOG.debug("PositionsController::deletePosition positionId={}", positionId);
    positionService.deletePosition(positionId);
    return ResponseEntity.noContent().build();
  }
}
