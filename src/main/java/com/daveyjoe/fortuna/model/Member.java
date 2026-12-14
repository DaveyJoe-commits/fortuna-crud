package com.daveyjoe.fortuna.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
@Entity
public class Member {

    @Id
    private int memId;
    private String memName;
    private long memDebt;

    public Member(int memId, String memName, int memDebt) {
        this.memId = memId;
        this.memName = memName;
        this.memDebt = memDebt;
    }

    public Member() {

    }
}