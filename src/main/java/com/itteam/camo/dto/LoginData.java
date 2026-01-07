package com.itteam.camo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class LoginData {
    private String authenticationToken;
    private String refreshToken;
    private Date expiresAt;
    private String username;
    private Integer companyId;
    private Integer userId;
    private String companyName;
    private byte[] companyPicture;
    private String companyPictureType;
    private String firstName;
    private String lastName;
    private String mail;
    private String oib;
    private byte[] picture;
    private String pictureType;
    private LocalDate licenceDate;
    private List<String> roles;
    private List<UserMessageDTO> userMessageList;
}
