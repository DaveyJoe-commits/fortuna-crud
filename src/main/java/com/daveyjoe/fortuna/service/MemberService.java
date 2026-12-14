package com.daveyjoe.fortuna.service;

import com.daveyjoe.fortuna.model.Member;
import com.daveyjoe.fortuna.repository.MemberRepoInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    MemberRepoInterface memberRepoInterface;

//    private List<Member> members = new ArrayList<>(Arrays.asList(
//            new Member(101,"David",2000),
//            new Member(102,"Jeemol",5000),
//            new Member(103,"Paulson",4000)));

    public List<Member> getMembers(){

        return memberRepoInterface.findAll();
    }

//    public Member getMemberById(int id){
//
//        return members.stream()
//                .filter(m -> m.getMemId() == id)
//                .findFirst()
//                .orElse(new Member(000, "Member not found", 404));
//    }

    public void addMember(Member member){

        memberRepoInterface.save(member);
    }

    public void updateMember(Member member) {

        memberRepoInterface.save(member);
    }

    public void deleteMember(Member member) {

        memberRepoInterface.delete(member);
    }
}
