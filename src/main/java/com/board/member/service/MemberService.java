package com.board.member.service;
import com.board.member.entity.Member;
import com.board.member.dto.request.MemberSignupRequest;
import com.board.member.dto.response.MemberSignupResponse;
import com.board.member.repository.MemberRepository;
import com.board.member.exception.DuplicateLoginIdException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public MemberService(MemberRepository memberRepository, PasswordEncoder passwordEncoder){
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public MemberSignupResponse signup(MemberSignupRequest request){
        String loginId = request.getLoginId();
        String password = request.getPassword();
        String name = request.getName();

        boolean exists = memberRepository.existsByLoginId(loginId);
        if(exists){
            throw new DuplicateLoginIdException("이미 존재하는 아이디입니다.");
        }

        String encodedPassword = passwordEncoder.encode(password);

        Member member = new Member(loginId, name, encodedPassword);
        Member savedMember = memberRepository.save(member);
        return new MemberSignupResponse(savedMember);
    }
}
