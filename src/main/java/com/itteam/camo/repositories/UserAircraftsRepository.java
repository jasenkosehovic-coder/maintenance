package com.itteam.camo.repositories;

import com.itteam.camo.entites.UserAircrafts;
import com.itteam.camo.entites.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserAircraftsRepository extends JpaRepository<UserAircrafts, Integer> {

  void deleteByUsers(Users users);

  void deleteByUsers_UserId(Integer userId);

  List<UserAircrafts> findByUsers_UserIdAndActiveTrue(Integer userId);
}
