package com.itteam.camo.mapper;

import com.itteam.camo.dto.UserDTO;
import com.itteam.camo.entites.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {

  @Mappings({
      @Mapping(source = "user", target = "userName"),
      @Mapping(source = "firstName", target = "userFirstName"),
      @Mapping(source = "lastName", target = "userLastName"),
      @Mapping(target = "companies", ignore = true),
      @Mapping(target = "userId", ignore = true),
      @Mapping(target = "userPassword", ignore = true),
      @Mapping(target = "active", expression = "java(1)"),
      @Mapping(target = "lastLogin", ignore = true),
      @Mapping(target = "refreshToken", ignore = true),
      @Mapping(target = "userAircraftses", ignore = true),
      @Mapping(target = "userRoleses", ignore = true)
  })
  Users toEntity(UserDTO dto);

  @Mappings({
      @Mapping(source = "userName", target = "user"),
      @Mapping(source = "userFirstName", target = "firstName"),
      @Mapping(source = "userLastName", target = "lastName"),
  })
  UserDTO toDto(Users user);
}