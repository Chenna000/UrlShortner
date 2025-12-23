package com.urlShortnerBackEnd.service;

import com.urlShortnerBackEnd.models.User;
import com.urlShortnerBackEnd.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    UserRepository userRepository;
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      //
        User user =userRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("User Not Found with username: "+username));

        return UserDetailsImpl.build(user);
    }
}
// Load user details from the database using the username
// Return a UserDetails object that Spring Security can use for authentication and authorization
// If the user is not found, throw a UsernameNotFoundException
// We will use the UserRepository to fetch user details from the database
// We will use the UserDetailsImpl class to convert the User entity to a UserDetails object
