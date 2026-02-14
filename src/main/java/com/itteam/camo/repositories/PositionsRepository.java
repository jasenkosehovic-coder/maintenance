package com.itteam.camo.repositories;

import com.itteam.camo.entities.Positions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PositionsRepository extends JpaRepository<Positions, Integer> {

  List<Positions> findByAircraftIdOrAircraftIdIsNullOrderByNameAsc(Integer aircraftId);

  List<Positions> findByAircraftIdOrAircraftIdIsNullAndActiveTrueOrderByNameAsc(Integer aircraftId);
}
