package com.board.member.dto.response;

import com.board.member.entity.Member;

public class MemberLoginResponse {
    private String loginId;
    private String name;
    private Long id;
    public MemberLoginResponse(Member member){
        this.loginId = member.getLoginId();
        this.name = member.getName();
        this.id = member.getId();
    }

    public Long getId(){return this.id;};
    public String getLoginId(){return this.loginId;};
    public String getName(){return this.name;};
}
