package com.itteam.camo.repositories;

import com.itteam.camo.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {

  @EntityGraph(attributePaths = {"userRoleses", "userRoleses.roles"})
  Optional<Users> findByUserName(String username);

  @EntityGraph(attributePaths = {
      "userRoleses",
      "userRoleses.roles",
      "userAircraftses",
      "userAircraftses.aircraft"
  })
  @Query("select u from Users u where u.userName = :user and u.password = :password and u.active = true and (u.licenceActiveUntil >= :now or u.licenceActiveUntil is null)")
  Users findByUserAndPass(@Param("user") String user,
                                    @Param("password") String password,
                                    @Param("now") LocalDate now);

  @EntityGraph(attributePaths = {
      "companies",
      "userRoleses",
      "userRoleses.roles",
      "userAircraftses",
      "userAircraftses.aircraft"
  })
  @Query("select u from Users u")
  List<Users> findAllWithRelations();

  List<Users> findAllByUserNameIn(List<String> userNames);
}
