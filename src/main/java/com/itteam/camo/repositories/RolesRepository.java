package com.itteam.camo.repositories;

import com.itteam.camo.entities.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Integer> {

  List<Roles> findAllByActiveTrueOrderByRoleCodeAsc();
}
