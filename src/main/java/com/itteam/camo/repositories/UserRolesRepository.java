package com.itteam.camo.repositories;

import com.itteam.camo.entities.UserRoles;
import com.itteam.camo.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRolesRepository extends JpaRepository<UserRoles, Integer> {

  void deleteByUsers(Users users);
}
