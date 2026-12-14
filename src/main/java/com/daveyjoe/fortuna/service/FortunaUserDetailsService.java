package com.daveyjoe.fortuna.service;

import com.daveyjoe.fortuna.model.UserPrincipal;
import com.daveyjoe.fortuna.model.Users;
import com.daveyjoe.fortuna.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class FortunaUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user = userRepo.findByUserName(username);

        if (user == null){
            throw new UsernameNotFoundException("User does not exist");
        }

        return new UserPrincipal(user);
    }
}
