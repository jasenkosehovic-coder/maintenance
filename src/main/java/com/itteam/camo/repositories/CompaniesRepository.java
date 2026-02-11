package com.itteam.camo.repositories;

import com.itteam.camo.entities.Companies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompaniesRepository extends JpaRepository<Companies, Integer> {

  List<Companies> findAllByActiveTrueOrderByNameAsc();
}
