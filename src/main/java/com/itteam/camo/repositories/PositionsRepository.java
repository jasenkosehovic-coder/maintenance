package com.itteam.camo.repositories;

import com.itteam.camo.entites.Positions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PositionsRepository extends JpaRepository<Positions, String> {

  List<Positions> findAllByOrderByNumberAsc();
}
