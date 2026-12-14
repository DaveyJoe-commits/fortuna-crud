package com.daveyjoe.fortuna.repository;

import com.daveyjoe.fortuna.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<Users, Integer> {

    Users findByUserName(String username);
}
