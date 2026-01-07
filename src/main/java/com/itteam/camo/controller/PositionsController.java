package com.itteam.camo.controller;

import com.itteam.camo.dto.PositionOptionDTO;
import com.itteam.camo.repositories.PositionsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
  public ResponseEntity<List<PositionOptionDTO>> getPositions() {
    LOG.debug("PositionsController::getPositions:entry");
    List<PositionOptionDTO> positions = positionsRepository.findAllByOrderByNumberAsc()
        .stream()
        .map(position -> new PositionOptionDTO(position.getNumber(), position.getName()))
        .toList();
    return ResponseEntity.ok(positions);
  }
}
