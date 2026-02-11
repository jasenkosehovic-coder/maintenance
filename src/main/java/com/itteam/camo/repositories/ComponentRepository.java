package com.itteam.camo.repositories;

import java.util.List;

import com.itteam.camo.entities.Component;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ComponentRepository extends JpaRepository<Component, Integer> {

  List<Component> findByUsers_UserIdAndActiveTrueOrderBySerialNumberAsc(Integer userId);

  List<Component> findByUsers_UserIdOrderBySerialNumberAsc(Integer userId);

  Optional<Component> findByComponentIdAndUsers_UserId(Integer componentId, Integer userId);
}
