package com.itteam.camo.security;

import com.itteam.camo.constants.Const;
import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.dto.AuthRequest;
import com.itteam.camo.dto.AuthResponse;
import com.itteam.camo.dto.LoginData;
import com.itteam.camo.dto.UserAircraftDTO;
import com.itteam.camo.entites.RevokedTokens;
import com.itteam.camo.entites.Users;
import com.itteam.camo.exception.AuthenticationFailedException;
import com.itteam.camo.repositories.RevokedTokensRepository;
import com.itteam.camo.repositories.UsersRepository;
import com.itteam.camo.service.UserContextService;
import com.itteam.camo.service.UserMessageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class AuthService {

  private final UsersRepository userRepository;
  private final JwtService jwtService;
  private final LoginAttemptService loginAttemptService;
  private final RevokedTokensRepository revokedTokensRepository;
  private final UserMessageService userMessageService;
  private final UserContextService userContextService;

  public AuthService(
      UsersRepository userRepository,
      JwtService jwtService,
      LoginAttemptService loginAttemptService,
      RevokedTokensRepository revokedTokensRepository,
      UserMessageService userMessageService,
      UserContextService userContextService) {

    this.userRepository = userRepository;
    this.jwtService = jwtService;
    this.loginAttemptService = loginAttemptService;
    this.revokedTokensRepository = revokedTokensRepository;
    this.userMessageService = userMessageService;
    this.userContextService = userContextService;
  }

  public LoginData authenticate(AuthRequest request, HttpServletRequest httpRequest) {

    String ip = httpRequest.getRemoteAddr();
    if (loginAttemptService.isBlocked(request.username(), ip)) {
      log.warn("Account is temporarily locked due to too many failed login attempts: {}", request.username());
      throw new AuthenticationFailedException(userMessageService.getMessage(ConstMsgId.ACCOUNT_LOCKED) + request.username());
    }

    Users user = userRepository.findByUserAndPass(request.username(), request.password(), LocalDate.now());
    if(user == null){
      log.warn("Invalid username or password: {}", request.username());
      loginAttemptService.loginFailed(request.username(), ip);
      throw new AuthenticationFailedException(userMessageService.getMessage(ConstMsgId.INVALID_UN_PASS));
    }
    loginAttemptService.loginSucceeded(request.username(), ip);

    var roles = user.getUserRoleses().stream()
        .map(ur -> ur.getRoles().getRoleCode())
        .toList();

    var accessToken = jwtService.generateAccessToken(user.getUserName(), roles);
    var refreshToken = jwtService.generateRefreshToken(user.getUserName());

    user.setRefreshToken(refreshToken);
    user.setLastLogin(LocalDateTime.now());
    userRepository.save(user);
    userContextService.clearUserPlaceholder(user.getUserName());
    userContextService.setPlaceholder(user);

    LoginData login = new LoginData();
    login.setAuthenticationToken(accessToken);
    login.setRefreshToken(refreshToken);
    login.setExpiresAt(jwtService.extractExpiration(accessToken));
    login.setUsername(user.getUserName());
    login.setRoles(roles);
    login.setFirstName(user.getFirstName());
    login.setLastName(user.getLastName());
    login.setMail(user.getMail());
    login.setOib(user.getOib());
    login.setPicture(user.getPicture());
    login.setPictureType(user.getPictureType());
    login.setLicenceDate(user.getLicenceActiveUntil() != null ? user.getLicenceActiveUntil() : null);
    login.setUserMessageList(userMessageService.getMessagesByType(Const.FE));
    var company = user.getCompanies();
    login.setCompanyId(company.getCompanyId());
    login.setCompanyName(company.getName());
    login.setCompanyPicture(company.getPicture());
    login.setCompanyPictureType(company.getPictureType());
    login.setUserId(user.getUserId());

    return login;
  }

  public AuthResponse refreshToken(String refreshToken) {
    var username = jwtService.extractUsername(refreshToken);
    var user = userRepository.findByUserName(username)
        .orElseThrow(() -> new AuthenticationFailedException(userMessageService.getMessage(ConstMsgId.INVALID_USER) + username));

    var roles = user.getUserRoleses().stream()
        .map(ur -> ur.getRoles().getRoleCode())
        .toList();

    if (!refreshToken.equals(user.getRefreshToken()) ||
        !jwtService.isRefreshTokenValid(refreshToken, user)) {
      log.warn("Invalid refresh token: {}", refreshToken);
      throw new AuthenticationFailedException("Invalid refresh token");
    }

    var newAccess = jwtService.generateAccessToken(username, roles);

    var newRefresh = jwtService.generateRefreshToken(username);

    user.setRefreshToken(newRefresh);
    userRepository.save(user);

    Date expiresAt = jwtService.extractExpiration(newAccess);
    return new AuthResponse(newAccess, newRefresh, expiresAt, user.getUserName(), roles);
  }

  public void logout(String username) {
    var user = userRepository.findByUserName(username)
        .orElseThrow(() -> new AuthenticationFailedException(userMessageService.getMessage(ConstMsgId.INVALID_UN_PASS)));

    user.setRefreshToken(null);
    user.setSysModifiedDate(LocalDateTime.now());
    userRepository.save(user);
  }

  public void revokeAccessToken(String accessToken) {
    String cleanedToken = accessToken.replace("Bearer ", "").trim();

    if (!cleanedToken.isEmpty() && !revokedTokensRepository.existsByToken(cleanedToken)) {
      revokedTokensRepository.save(new RevokedTokens(cleanedToken));
    }
  }

  private List<UserAircraftDTO> toActiveUserAircrafts(Users user) {
    if (user.getUserAircraftses() == null || user.getUserAircraftses().isEmpty()) {
      return List.of();
    }

    return user.getUserAircraftses().stream()
        .filter(userAircraft -> userAircraft.isActive()
            && userAircraft.getAircraft() != null
            && userAircraft.getAircraft().isActive())
        .map(userAircraft -> {
          var aircraft = userAircraft.getAircraft();
          String modelName = aircraft.getModelName() != null ? aircraft.getModelName() : "";
          String registration = aircraft.getRegistration() != null ? aircraft.getRegistration() : "";
          String modelRegistration = (modelName + " - " + registration).trim();
          return new UserAircraftDTO(aircraft.getAircraftId(), modelRegistration, userAircraft.isDefaultAircraft());
        })
        .toList();
  }
}
