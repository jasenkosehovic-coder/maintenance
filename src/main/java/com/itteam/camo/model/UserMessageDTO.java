package com.itteam.camo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserMessageDTO {
    private String messageCode;
    private String messageText;
}
