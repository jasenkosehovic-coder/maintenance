package com.itteam.camo.repositories;

import com.itteam.camo.entites.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {
  List<Users> findAll();

  Optional<Users> findByUserName(String username);

  @Query("select u from Users u where u.userName = :user and u.userPassword = :password and u.active = 1")
  Optional<Users> findByUserAndPass(@Param("user") String user, @Param("password") String password);
}