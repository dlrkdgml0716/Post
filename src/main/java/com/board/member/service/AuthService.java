package com.board.member.service;

import com.board.member.entity.Member;
import com.board.member.dto.request.MemberLoginRequest;
import com.board.member.dto.response.MemberLoginResponse;
import com.board.member.exception.LoginFailedException;
import com.board.member.repository.MemberRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthService {
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthService(MemberRepository memberRepository, PasswordEncoder passwordEncoder){
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public MemberLoginResponse memberLoginResponse(MemberLoginRequest memberLoginRequest){
        String loginId = memberLoginRequest.getLoginId();
        String password = memberLoginRequest.getPassword();

        Optional<Member> result = memberRepository.findByLoginId(loginId);
        if(result.isEmpty()){
            throw new LoginFailedException("아이디 또는 비밀번호가 일치하지 않습니다.");
        }
        Member member = result.get();
        boolean matches = passwordEncoder.matches(password, member.getPassword());

        if(matches){
            return new MemberLoginResponse(member);
        }
        else throw new LoginFailedException("아이디 또는 비밀번호가 일치하지 않습니다.");
    }
}
