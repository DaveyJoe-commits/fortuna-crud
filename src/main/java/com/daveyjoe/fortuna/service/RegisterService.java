package com.daveyjoe.fortuna.service;

import com.daveyjoe.fortuna.model.Users;
import com.daveyjoe.fortuna.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterService {

    @Autowired
    UserRepo userRepo;

    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);

    public Users registerUser(Users user) {

        String originalPassword = user.getPassWord();
        user.setPassWord(bCryptPasswordEncoder.encode(user.getPassWord()));

        userRepo.save(user);

        user.setPassWord(originalPassword);

        return user;

    }
}
