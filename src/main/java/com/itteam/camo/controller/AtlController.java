package com.itteam.camo.controller;

import com.itteam.camo.dto.AtlOptionsResponse;
import com.itteam.camo.dto.AtlPayloadRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/atl")
public class AtlController {

  @GetMapping("/{code}")
  public ResponseEntity<AtlOptionsResponse> getAtlOptions(@PathVariable String code) {
    log.debug("AtlController::getAtlOptions:entry:code={}", code);
    return ResponseEntity.ok(AtlOptionsResponse.empty());
  }

  @PostMapping
  public ResponseEntity<Void> createAtl(@RequestBody AtlPayloadRequest payload) {
    log.debug("AtlController::createAtl:entry:atlNumber={}", payload.atlNumber());
    return ResponseEntity.ok().build();
  }
}
