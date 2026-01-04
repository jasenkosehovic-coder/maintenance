package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {

  private String userName;
  private String password;
  private String firstName;
  private String lastName;
  private Integer companyId;
  private String oib;
  private String mail;
  private LocalDate licenceDate;
  private Boolean active;
  private List<Integer> roleIds;
}
