package com.junu.clonereddit.services;

import com.junu.clonereddit.model.User;
import com.junu.clonereddit.model.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailService implements UserDetailsService {

    private final UserRepo userRepo;

    public UserDetailService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user =  userRepo.findByEmail(username).
               orElseThrow(() -> new UsernameNotFoundException("email not found "+username));

       return (UserDetails) user;
    }
}
