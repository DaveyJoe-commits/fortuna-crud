package com.daveyjoe.fortuna.controller;

import com.daveyjoe.fortuna.model.Member;
import com.daveyjoe.fortuna.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class FortunaController {

    @Autowired
    MemberService memberService;

    @GetMapping("/")
    public String greet(){

        return "Welcome to Fortuna";
    }

    @GetMapping("/members")
    public List<Member> getMembers(){

        return memberService.getMembers();
    }
//
//    @GetMapping("/members/{memId}")
//    public Member getMemberById(@PathVariable int memId){
//
//        return memberService.getMemberById(memId);
//    }

    @PostMapping("/members")
    public void addMember(@RequestBody Member member){
        memberService.addMember(member);
    }

    @PutMapping("/members")
    public void updateMember(@RequestBody Member member){

        memberService.updateMember(member);
    }

    @DeleteMapping("/members")
    public void deleteMember(@RequestBody Member member){

        memberService.deleteMember(member);
    }
}
