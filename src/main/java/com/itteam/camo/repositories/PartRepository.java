package com.itteam.camo.repositories;

import com.itteam.camo.entites.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartRepository extends JpaRepository<Part, Integer> {

  List<Part> findByAircraftIdOrAircraftIdIsNullOrderByNameAsc(Integer aircraftId);

  List<Part> findByAircraftIdOrAircraftIdIsNullAndActiveTrueOrderByNameAsc(Integer aircraftId);
}
