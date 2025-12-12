package com.itteam.camo.controller;

import com.itteam.camo.dto.AppInfoDataDTO;
import com.itteam.camo.model.MailContent;
import com.itteam.camo.model.NotificationEmail;
import com.itteam.camo.service.MailContentBuilder;
import com.itteam.camo.service.MailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.info.BuildProperties;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

/**
 * Application info controller.
 */
@RestController
@RequestMapping("/api/v1/appinfo")
public class AppInfoController {

  private static final Logger LOG = LoggerFactory.getLogger(AppInfoController.class);
  public static final String DEFAULT = "default";

  private final BuildProperties buildProperties;

  private final Environment env;
  private final MailService mailService;
  private final MailContentBuilder mailContentBuilder;

  @Value("${app.frontend.baseUrl}")
  private String baseUrl;

  public AppInfoController(
      BuildProperties buildProperties,
      Environment env,
      MailService mailService,
      MailContentBuilder mailContentBuilder) {

    this.buildProperties = buildProperties;
    this.env = env;
    this.mailService = mailService;
    this.mailContentBuilder = mailContentBuilder;
  }

  /**
   * Gets application info data.
   *
   * @return the application info data
   */
  @GetMapping()
  public ResponseEntity<AppInfoDataDTO> getAppInfoData() {
    LOG.debug("AppInfoController::getAppInfoData:entry");
    AppInfoDataDTO appInfoDataDTO = new AppInfoDataDTO();
    appInfoDataDTO.setVersion(buildProperties.getVersion());
    appInfoDataDTO.setEnv(Arrays.stream(env.getActiveProfiles()).findFirst().orElse(DEFAULT));
    appInfoDataDTO.setBaseUrl(baseUrl);
    ResponseEntity<AppInfoDataDTO> result = ResponseEntity.ok(appInfoDataDTO);
    LOG.info("AppInfoController::baseUrl: {}", baseUrl);
    LOG.debug("AppInfoController::getAppInfoData:exit");
    sendInfoMail(appInfoDataDTO);
    return result;
  }

  private void sendInfoMail(AppInfoDataDTO appInfoDataDTO) {
    MailContent content = MailContent.builder()
        .message(appInfoDataDTO.getBaseUrl())
        .contact(appInfoDataDTO.getEnv())
        .company(appInfoDataDTO.getVersion())
        .signature("Jasenko").build();
    String message =
        mailContentBuilder.build(content, "notificationMailTmplate");
    NotificationEmail notificationEmail = NotificationEmail.builder()
        .body(message)
        .subject("Test CAMO mail")
        .recipient(new String[]{"jasenko.sehovic@gmail.com"})
        .sendFrom("jasenko@email.com").build();
    //mailService.sendMail(notificationEmail);//TODO this is for testing only sending email
  }
}
