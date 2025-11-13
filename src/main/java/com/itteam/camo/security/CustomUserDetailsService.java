package com.itteam.camo.security;

import com.itteam.camo.repositories.UsersRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  private final UsersRepository userRepository;

  public CustomUserDetailsService(UsersRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    var user = userRepository.findByUserName(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    return User.builder()
        .username(user.getUserName())
        .password(user.getUserPassword())
        .roles(String.valueOf(user.getUserRoleses()))
        .build();
  }
}
