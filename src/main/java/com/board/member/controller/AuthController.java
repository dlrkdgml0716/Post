package com.board.member.controller;

import com.board.member.dto.request.MemberLoginRequest;
import com.board.member.dto.response.MemberLoginResponse;
import com.board.member.exception.LogoutFailedException;
import com.board.member.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//request.getSession()	    기존 세션 조회, 없다면 생성
//request.getSession(false)	기존 세션 조회, 없다면 null 반환
//request.changeSessionId()	기존 세션 ID 교체
//session.setAttribute()	세션에 데이터 저장
//session.getAttribute()	세션에 저장된 데이터 조회
//session.invalidate()	    세션 무효화
//session.getId()	        세션 ID 조회

@RestController
@RequestMapping("/api")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){this.authService = authService;}

    @PostMapping("/login")
    public ResponseEntity<MemberLoginResponse> login(
            @Valid @RequestBody MemberLoginRequest memberLoginRequest,
            HttpServletRequest request){
        MemberLoginResponse memberLoginResponse = authService.memberLoginResponse(memberLoginRequest);

        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("LOGIN_MEMBER_ID", memberLoginResponse.getId());
        return ResponseEntity.ok(memberLoginResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if(session != null && session.getAttribute("LOGIN_MEMBER_ID") != null){
            session.invalidate();
        }
        else{
            throw new LogoutFailedException("먼저 로그인을 해주세요.");
        }
        return ResponseEntity.noContent().build();
        // 1. 기존 세션 조회
        // 2. 로그인 여부 확인
        // 3. 세션 무효화
        // 4. 204 No Content 반환

    }
}
