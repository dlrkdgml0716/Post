package com.board.member.dto.request;

import jakarta.validation.constraints.NotBlank;

public class MemberLoginRequest {
    @NotBlank(message = "아이디를 입력해주세요.")
    private String loginId;
    @NotBlank(message = "비밀번호를 입력해주세요.")
    private String password;
    public String getLoginId(){return this.loginId;}
    public String getPassword(){return this.password;}
}
