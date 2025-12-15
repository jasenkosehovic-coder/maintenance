package com.itteam.camo.controller;

import com.itteam.camo.constants.Const;
import com.itteam.camo.dto.UserMessageDTO;
import com.itteam.camo.service.UserMessageService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.itteam.camo.constants.ConstMsgId.INVALID_USER;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/usermessage")
public class UserMessageController {

  private final UserMessageService userMessageService;

  @PreAuthorize("hasAnyRole('admin', 'user')")
  @GetMapping("/be")
  public ResponseEntity<List<UserMessageDTO>> getUserMessageBe() {
    log.debug("UserMessageController::getUserMessage:entry:BE");
    log.info("UserMessageService::test user messages::{}", userMessageService.getMessage(INVALID_USER));
    List<UserMessageDTO> messages = userMessageService.getMessagesByType(Const.BE);
    return ResponseEntity.ok(messages);
  }

  @GetMapping("/fe")
  public ResponseEntity<List<UserMessageDTO>> getUserMessageFe() {
    log.debug("UserMessageController::getUserMessage:entry:FE");
    List<UserMessageDTO> messages = userMessageService.getMessagesByType(Const.FE);
    return ResponseEntity.ok(messages);
  }

}