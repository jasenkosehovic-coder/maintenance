package com.itteam.camo.controller;

import com.itteam.camo.constants.Const;
import com.itteam.camo.model.UserMessageDTO;
import com.itteam.camo.service.MessageService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/api/usermessage")
public class UserMessageController {

  private final MessageService messageService;

  public ResponseEntity<List<UserMessageDTO>> getUserMessageBe() {
    log.debug("UserMessageController::getUserMessage:entry:BE");
    List<UserMessageDTO> messages = messageService.getMessagesByType(Const.BE);
    return ResponseEntity.ok(messages);
  }

  public ResponseEntity<List<UserMessageDTO>> getUserMessageFe() {
    log.debug("UserMessageController::getUserMessage:entry:FE");
    List<UserMessageDTO> messages = messageService.getMessagesByType(Const.FE);
    return ResponseEntity.ok(messages);
  }

}