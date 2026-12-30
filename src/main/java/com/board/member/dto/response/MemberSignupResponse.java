package com.board.member.dto.response;
import com.board.member.entity.Member;

import java.time.LocalDateTime;

public class MemberSignupResponse {
    private String loginId;
    private String name;
    private LocalDateTime createdAt;
    public MemberSignupResponse(Member member) {
        this.loginId = member.getLoginId();
        this.name = member.getName();
        this.createdAt = member.getCreatedAt();
    }
    public String getLoginId() {
        return this.loginId;
    }
    public String getName() {
        return this.name;
    }
    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }
}