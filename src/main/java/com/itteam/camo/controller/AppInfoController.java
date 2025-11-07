package com.itteam.camo.controller;

import com.itteam.camo.domain.AppInfoData;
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
@RequestMapping("/api/appinfo")
public class AppInfoController {

    private static final Logger LOG = LoggerFactory.getLogger(AppInfoController.class);
    public static final String DEFAULT = "default";

    private final BuildProperties buildProperties;

    private final Environment env;

    @Value("${app.frontend.baseUrl}")
    private String baseUrl;

    public AppInfoController(BuildProperties buildProperties, Environment env) {
        this.buildProperties = buildProperties;
        this.env = env;
    }

    /**
     * Gets application info data.
     *
     * @return the application info data
     */
    @GetMapping()
    public ResponseEntity<AppInfoData> getAppInfoData() {
        LOG.debug("AppInfoController::getAppInfoData:entry");
        AppInfoData appInfoData = new AppInfoData();
        appInfoData.setVersion(buildProperties.getVersion());
        appInfoData.setEnv(Arrays.stream(env.getActiveProfiles()).findFirst().orElse(DEFAULT));
        appInfoData.setBaseUrl(baseUrl);
        ResponseEntity<AppInfoData> result = ResponseEntity.ok(appInfoData);
        LOG.info("AppInfoController::baseUrl: {}", baseUrl);
        LOG.debug("AppInfoController::getAppInfoData:exit");
        return result;
    }
}
