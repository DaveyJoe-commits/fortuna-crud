package com.daveyjoe.fortuna.controller;

import com.daveyjoe.fortuna.model.Users;
import com.daveyjoe.fortuna.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FortunaRegisterController {

    @Autowired
    RegisterService registerService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user){

        return registerService.registerUser(user);
    }
}
