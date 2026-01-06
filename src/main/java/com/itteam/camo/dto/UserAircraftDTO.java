package com.itteam.camo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAircraftDTO {

  private int id;
  private String modelRegistration;
  private Boolean defaultAircraft;
}
