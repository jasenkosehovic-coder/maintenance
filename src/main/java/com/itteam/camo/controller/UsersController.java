package com.itteam.camo.controller;

import com.itteam.camo.dto.UserRequestDTO;
import com.itteam.camo.dto.UserResponseDTO;
import com.itteam.camo.entites.Users;
import com.itteam.camo.service.UsersService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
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
@RequestMapping("/api/v1/users")
public class UsersController {

  private static final Logger LOG = LoggerFactory.getLogger(UsersController.class);

  private final UsersService usersService;

  public UsersController(
      UsersService usersService) {
    this.usersService = usersService;
  }

  @GetMapping
  public ResponseEntity<List<UserResponseDTO>> getUsers() {
    LOG.debug("UsersController::getUsers:entry");
    List<UserResponseDTO> users = usersService.getUsers();
    return ResponseEntity.ok(users);
  }

  @PostMapping
  @Transactional
  public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO request) {
    LOG.debug("UsersController::createUser:entry:userName={}", request.getUserName());
    Users saved = usersService.createUser(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(usersService.toResponseUserDto(saved));
  }

  @PutMapping("/{userName}")
  @Transactional
  public ResponseEntity<UserResponseDTO> updateUser(
      @PathVariable String userName,
      @RequestBody UserRequestDTO request) {
    LOG.debug("UsersController::updateUser:entry:userName={}", userName);
    Users saved = usersService.updateUser(userName, request);
    return ResponseEntity.ok(usersService.toResponseUserDto(saved));
  }

  @DeleteMapping("/{userName}")
  @Transactional
  public ResponseEntity<Void> deleteUser(@PathVariable String userName) {
    LOG.debug("UsersController::deleteUser:entry:userName={}", userName);
    usersService.deleteUser(userName);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/delete-many")
  @Transactional
  public ResponseEntity<Void> deleteUsers(@RequestBody List<String> userNames) {
    LOG.debug("UsersController::deleteUsers:entry:count={}", userNames != null ? userNames.size() : 0);
    usersService.deleteUsers(userNames);
    return ResponseEntity.noContent().build();
  }
}
