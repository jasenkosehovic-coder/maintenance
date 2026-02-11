package com.itteam.camo.mapper;

import com.itteam.camo.dto.UserDTO;
import com.itteam.camo.entities.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {

  @Mappings({
      @Mapping(source = "user", target = "userName"),
      @Mapping(source = "firstName", target = "firstName"),
      @Mapping(source = "lastName", target = "lastName"),
      @Mapping(target = "companies", ignore = true),
      @Mapping(target = "userId", ignore = true),
      @Mapping(target = "password", ignore = true),
      @Mapping(target = "active", expression = "java(true)"),
      @Mapping(target = "lastLogin", ignore = true),
      @Mapping(target = "refreshToken", ignore = true),
      @Mapping(target = "userAircraftses", ignore = true),
      @Mapping(target = "userRoleses", ignore = true)
  })
  Users toEntity(UserDTO dto);

  @Mappings({
      @Mapping(source = "userName", target = "user"),
      @Mapping(source = "firstName", target = "firstName"),
      @Mapping(source = "lastName", target = "lastName"),
  })
  UserDTO toDto(Users user);
}