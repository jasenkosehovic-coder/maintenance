package com.itteam.camo.controller;

import com.itteam.camo.dto.PartOptionDTO;
import com.itteam.camo.repositories.PartRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parts")
public class PartsController {

  private static final Logger LOG = LoggerFactory.getLogger(PartsController.class);

  private final PartRepository partRepository;

  public PartsController(PartRepository partRepository) {
    this.partRepository = partRepository;
  }

  @GetMapping
  public ResponseEntity<List<PartOptionDTO>> getParts() {
    LOG.debug("PartsController::getParts:entry");
    List<PartOptionDTO> parts = partRepository.findAllByOrderByNumberAsc()
        .stream()
        .map(part -> new PartOptionDTO(part.getNumber(), part.getName()))
        .toList();
    return ResponseEntity.ok(parts);
  }
}
