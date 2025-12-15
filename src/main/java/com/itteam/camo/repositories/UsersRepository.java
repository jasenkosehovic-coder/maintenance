package com.itteam.camo.repositories;

import com.itteam.camo.entites.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {

  @EntityGraph(attributePaths = {"userRoleses", "userRoleses.roles"})
  Optional<Users> findByUserName(String username);

  @EntityGraph(attributePaths = {"userRoleses", "userRoleses.roles"})
  @Query("select u from Users u where u.userName = :user and u.userPassword = :password and u.active = 1 and (u.licenceActiveUntil >= :now or u.licenceActiveUntil is null)")
  Users findByUserAndPass(@Param("user") String user,
                                    @Param("password") String password,
                                    @Param("now") LocalDateTime now);
}
