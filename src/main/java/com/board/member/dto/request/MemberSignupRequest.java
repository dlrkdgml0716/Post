package com.board.member.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class MemberSignupRequest {
    @NotBlank(message = "아이디는 필수 입력 항목입니다.") // 유효성 검증 1. null, 빈문자열, 공백만 있는 문자열 거부
    @Size(min = 6, message = "아이디는 6자 이상이어야 합니다.") // 유효성 검증 2. 최소 문자열 길이 6
    @Size(max = 12, message = "아이디는 12자 이하여야 합니다.") // 유효성 검증 3. 최대 문자열 길이 12
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "아이디는 영문과 숫자만 사용 가능합니다.")
    private String loginId;

    @NotBlank(message = "비밀번호는 필수 입력 항목입니다.") // 유효성 검증 1. null, 빈문자열, 공백만 있는 문자열 거부
    @Size(min = 8, message = "비밀번호는 8자 이상이어야 합니다.") // 유효성 검증 2. 최소 문자열 길이 8
    @Size(max = 16, message = "비밀번호는 16자 이하여야 합니다.") // 유효성 검증 3. 최대 문자열 길이 16
    @Pattern(regexp = ".*[!@#$%^&*()_+=-].*", message = "비밀번호에 특수문자가 1개 이상 포함되어야 합니다.")
    private String password;

    @NotBlank(message = "이름은 필수 입력 항목입니다.") // 유효성 검증 1. null, 빈문자열, 공백만 있는 문자열 거부
    @Size(min = 2, message = "이름은 2자 이상이어야 합니다.") // 유효성 검증 2. 최소 문자열 길이 2
    @Size(max = 10, message = "이름은 10자 이하여야 합니다.") // 유효성 검증 3. 최대 문자열 길이 10
    private String name;

    public String getLoginId(){
        return this.loginId;
    }
    public String getPassword(){
        return this.password;
    }
    public String getName(){
        return this.name;
    }
}
