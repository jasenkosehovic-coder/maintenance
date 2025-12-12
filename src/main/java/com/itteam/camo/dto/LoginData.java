package com.itteam.camo.dto;

import lombok.Getter;
import lombok.Setter;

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
    private String companyName;
    private String firstName;
    private String lastName;
    private List<String> roles;
    private List<UserMessageDTO> userMessageList;
}
