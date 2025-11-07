package com.itteam.camo.repositories;

import com.itteam.camo.entites.UserMessage;
import com.itteam.camo.entites.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMessageRepository extends JpaRepository<UserMessage, String> {

  List<UserMessage> findAll();
  UserMessage findByCode(String code);
  List<UserMessage> findByTypeMessage(String type);
}
