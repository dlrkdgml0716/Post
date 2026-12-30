package com.board.member.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String loginId;
    private String name;
    private String password;
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Member(){}
    public Member(String loginId, String name, String password) {
        this.loginId = loginId;
        this.name = name;
        this.password = password;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId(){
        return this.id;
    }
    public String getLoginId(){
        return this.loginId;
    }
    public String getName(){
        return this.name;
    }
    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }
    public String getPassword(){return this.password;};
}
