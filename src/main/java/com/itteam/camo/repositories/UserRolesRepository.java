package com.itteam.camo.repositories;

import com.itteam.camo.entites.UserRoles;
import com.itteam.camo.entites.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRolesRepository extends JpaRepository<UserRoles, Integer> {

  void deleteByUsers(Users users);
}
