package com.board.member.controller;
import com.board.member.service.MemberService;
import com.board.member.dto.request.MemberSignupRequest;
import com.board.member.dto.response.MemberSignupResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService){
        this.memberService = memberService;
    }
    @PostMapping
    public ResponseEntity<MemberSignupResponse> signup(
            @Valid @RequestBody MemberSignupRequest request) {

        MemberSignupResponse memberSignupResponse = memberService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(memberSignupResponse);
    }
}
