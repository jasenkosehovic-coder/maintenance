package com.itteam.camo.controller;

import com.itteam.camo.dto.PartOptionDTO;
import com.itteam.camo.dto.PartRequestDTO;
import com.itteam.camo.dto.PartResponseDTO;
import com.itteam.camo.service.PartService;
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
@RequestMapping("/api/v1/parts")
public class PartsController {

  private static final Logger LOG = LoggerFactory.getLogger(PartsController.class);

  private final PartService partService;

  public PartsController(PartService partService) {
    this.partService = partService;
  }

  @GetMapping
  public ResponseEntity<List<PartResponseDTO>> getParts(@RequestParam(required = false) Integer aircraftId) {
    LOG.debug("PartsController::getParts:entry aircraftId={}", aircraftId);
    List<PartResponseDTO> parts = partService.findParts(aircraftId);
    return ResponseEntity.ok(parts);
  }

  @GetMapping("/options")
  public ResponseEntity<List<PartOptionDTO>> getPartsOptions(@RequestParam(required = false) Integer aircraftId) {
    LOG.debug("PartsController::getPartsOptions:entry aircraftId={}", aircraftId);
    List<PartOptionDTO> parts = partService.findPartOptions(aircraftId);
    return ResponseEntity.ok(parts);
  }

  @PostMapping
  public ResponseEntity<PartResponseDTO> createPart(@RequestBody PartRequestDTO request) {
    LOG.debug("PartsController::createPart");
    PartResponseDTO saved = partService.createPart(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
  }

  @PutMapping("/{partId}")
  public ResponseEntity<PartResponseDTO> updatePart(
      @PathVariable Integer partId,
      @RequestBody PartRequestDTO request) {
    LOG.debug("PartsController::updatePart partId={}", partId);
    PartResponseDTO saved = partService.updatePart(partId, request);
    return ResponseEntity.ok(saved);
  }

  @DeleteMapping("/{partId}")
  public ResponseEntity<Void> deletePart(@PathVariable Integer partId) {
    LOG.debug("PartsController::deletePart partId={}", partId);
    partService.deletePart(partId);
    return ResponseEntity.noContent().build();
  }
}
