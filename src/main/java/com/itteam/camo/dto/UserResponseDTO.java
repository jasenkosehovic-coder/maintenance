package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {

  private String userName;
  private String firstName;
  private String lastName;
  private Integer company;
  private String oib;
  private String mail;
  private List<Integer> roles;
  private LocalDate licenceDate;
  private Boolean active;
}
