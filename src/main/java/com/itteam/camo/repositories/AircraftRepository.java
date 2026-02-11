package com.itteam.camo.repositories;

import com.itteam.camo.entities.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AircraftRepository extends JpaRepository<Aircraft, Integer> {

  List<Aircraft> findAllByActiveTrueOrderByMakeNameAscModelNameAsc();
}
