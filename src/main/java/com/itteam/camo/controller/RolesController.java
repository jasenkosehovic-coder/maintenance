package com.itteam.camo.controller;

import com.itteam.camo.dto.RoleOptionDTO;
import com.itteam.camo.repositories.RolesRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RolesController {

  private static final Logger LOG = LoggerFactory.getLogger(RolesController.class);

  private final RolesRepository rolesRepository;

  public RolesController(RolesRepository rolesRepository) {
    this.rolesRepository = rolesRepository;
  }

  @GetMapping
  public ResponseEntity<List<RoleOptionDTO>> getActiveRoles() {
    LOG.debug("RolesController::getActiveRoles:entry");
    List<RoleOptionDTO> roles = rolesRepository.findAllByActiveTrueOrderByRoleCodeAsc()
        .stream()
        .map(role -> new RoleOptionDTO(role.getRoleId(), role.getRoleCode()))
            .toList();
    return ResponseEntity.ok(roles);
  }
}
