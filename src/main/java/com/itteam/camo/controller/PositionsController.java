package com.itteam.camo.controller;

import com.itteam.camo.dto.PositionOptionDTO;
import com.itteam.camo.repositories.PositionsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/positions")
public class PositionsController {

  private static final Logger LOG = LoggerFactory.getLogger(PositionsController.class);

  private final PositionsRepository positionsRepository;

  public PositionsController(PositionsRepository positionsRepository) {
    this.positionsRepository = positionsRepository;
  }

  @GetMapping
  public ResponseEntity<List<PositionOptionDTO>> getPositions(@RequestParam(required = false) Integer aircraftId) {
    LOG.debug("PositionsController::getPositions:entry aircraftId={}", aircraftId);
    List<PositionOptionDTO> positions =
        positionsRepository.findByAircraftIdOrAircraftIdIsNullOrderByNameAsc(aircraftId)
        .stream()
        .map(position -> new PositionOptionDTO(position.getPositionId(), position.getName(), position.getAircraftId()))
        .toList();
    return ResponseEntity.ok(positions);
  }
}
