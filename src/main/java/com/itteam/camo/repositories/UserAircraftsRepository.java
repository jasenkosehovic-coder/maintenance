package com.itteam.camo.repositories;

import com.itteam.camo.entities.UserAircrafts;
import com.itteam.camo.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAircraftsRepository extends JpaRepository<UserAircrafts, Integer> {

  void deleteByUsers(Users users);

  void deleteByUsers_UserId(Integer userId);

  List<UserAircrafts> findByUsers_UserIdAndActiveTrue(Integer userId);

  Optional<UserAircrafts> findByUsers_UserIdAndAircraft_AircraftId(Integer userId, Integer aircraftId);
}
