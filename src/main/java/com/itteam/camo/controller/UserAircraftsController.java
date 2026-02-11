package com.itteam.camo.controller;

import com.itteam.camo.dto.UserAircraftDTO;
import com.itteam.camo.entities.UserAircrafts;
import com.itteam.camo.repositories.UserAircraftsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user-aircrafts")
public class UserAircraftsController {

  private static final Logger LOG = LoggerFactory.getLogger(UserAircraftsController.class);

  private final UserAircraftsRepository userAircraftsRepository;

  public UserAircraftsController(UserAircraftsRepository userAircraftsRepository) {
    this.userAircraftsRepository = userAircraftsRepository;
  }

  @GetMapping("/{userId}")
  public ResponseEntity<List<UserAircraftDTO>> getActiveAircraftsByUser(@PathVariable Integer userId) {
    LOG.debug("UserAircraftsController::getActiveAircraftsByUser userId={}", userId);
    List<UserAircraftDTO> aircrafts = java.util.Optional.ofNullable(userAircraftsRepository
        .findByUsers_UserIdAndActiveTrue(userId))
        .orElse(List.of())
        .stream()
        .filter(userAircraft -> userAircraft.getAircraft() != null && userAircraft.getAircraft().isActive())
        .map(this::toDto)
        .toList();
    return ResponseEntity.ok(aircrafts);
  }

  private UserAircraftDTO toDto(UserAircrafts userAircraft) {
    var aircraft = userAircraft.getAircraft();
    String modelName = aircraft.getModelName() != null ? aircraft.getModelName() : "";
    String registration = aircraft.getRegistration() != null ? aircraft.getRegistration() : "";
    String modelRegistration = (modelName + " - " + registration).trim();
    return new UserAircraftDTO(aircraft.getAircraftId(), modelRegistration, userAircraft.isDefaultAircraft());
  }
}
