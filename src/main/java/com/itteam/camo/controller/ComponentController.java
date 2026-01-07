package com.itteam.camo.controller;

import com.itteam.camo.dto.ComponentRequestDTO;
import com.itteam.camo.dto.ComponentResponseDTO;
import com.itteam.camo.service.ComponentService;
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
@RequestMapping("/api/v1/components")
public class ComponentController {

  private static final Logger LOG = LoggerFactory.getLogger(ComponentController.class);

  private final ComponentService componentService;

  public ComponentController(ComponentService componentService) {
    this.componentService = componentService;
  }

  @GetMapping("/user/{userId}")
  public ResponseEntity<List<ComponentResponseDTO>> getActiveComponentsByUser(@PathVariable Integer userId) {
    LOG.debug("ComponentController::getActiveComponentsByUser userId={}", userId);
    List<ComponentResponseDTO> components = componentService.findActiveComponentsByUserId(userId);
    return ResponseEntity.ok(components);
  }

  @PostMapping("/user/{userId}")
  public ResponseEntity<ComponentResponseDTO> createComponent(
      @PathVariable Integer userId,
      @RequestBody ComponentRequestDTO request) {
    LOG.debug("ComponentController::createComponent userId={}", userId);
    ComponentResponseDTO saved = componentService.createComponentForUser(userId, request);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
  }

  @PutMapping("/user/{userId}/{componentId}")
  public ResponseEntity<ComponentResponseDTO> updateComponent(
      @PathVariable Integer userId,
      @PathVariable Integer componentId,
      @RequestBody ComponentRequestDTO request) {
    LOG.debug("ComponentController::updateComponent userId={} componentId={}", userId, componentId);
    ComponentResponseDTO saved = componentService.updateComponentForUser(userId, componentId, request);
    return ResponseEntity.ok(saved);
  }

  @DeleteMapping("/user/{userId}/{componentId}")
  public ResponseEntity<Void> deleteComponent(
      @PathVariable Integer userId,
      @PathVariable Integer componentId) {
    LOG.debug("ComponentController::deleteComponent userId={} componentId={}", userId, componentId);
    componentService.deleteComponentForUser(userId, componentId);
    return ResponseEntity.noContent().build();
  }
}
