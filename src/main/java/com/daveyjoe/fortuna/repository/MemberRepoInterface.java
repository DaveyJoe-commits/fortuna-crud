package com.daveyjoe.fortuna.repository;

import com.daveyjoe.fortuna.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Repository
public interface MemberRepoInterface extends JpaRepository<Member, Integer> {
}
