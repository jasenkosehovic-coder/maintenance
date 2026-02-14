package com.itteam.camo.repositories;

import com.itteam.camo.entities.RevokedTokens;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RevokedTokensRepository extends JpaRepository<RevokedTokens, Integer> {
  List<RevokedTokens> findAll();

  Optional<RevokedTokens> findByToken(String token);

  boolean existsByToken(String token);
}