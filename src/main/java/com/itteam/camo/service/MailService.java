package com.itteam.camo.service;

import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.exception.BusinessRuleException;
import com.itteam.camo.model.NotificationEmail;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Slf4j
@Service
@AllArgsConstructor
public
class MailService {

  private final JavaMailSender mailSender;
  private final UserMessageService userMessageService;


  @Async
  public void sendMail(NotificationEmail notificationEmail) {
    MimeMessagePreparator messagePreparator = mimeMessage -> {
      MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage);
      messageHelper.setFrom(notificationEmail.getSendFrom());
      messageHelper.setTo(notificationEmail.getRecipient());
      if (notificationEmail.getAttachmentName() != null && notificationEmail.getAttachmentFile() != null) {
        messageHelper.addAttachment(notificationEmail.getAttachmentName(), notificationEmail.getAttachmentFile());
      }
      messageHelper.setSubject(notificationEmail.getSubject());
      messageHelper.setText(notificationEmail.getBody());
    };
    try {
      mailSender.send(messagePreparator);
      log.info(
          "Email sent to: " + Arrays.stream(notificationEmail.getRecipient()).findFirst().orElse("No mail address."));
    } catch (MailException e) {
      log.error("Exception occurred when sending mail", e);
      throw new BusinessRuleException(
          userMessageService.getMessage(ConstMsgId.ERROR_SENDING_MAIL) + Arrays.stream(notificationEmail.getRecipient()).findFirst());
    }
  }
}