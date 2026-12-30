package com.board.post.controller;

import com.board.post.dto.request.PostCreateRequest;
import com.board.post.dto.request.PostUpdateRequest;
import com.board.post.dto.response.PostDetailResponse;
import com.board.post.dto.response.PostListResponse;
import com.board.post.exception.UnauthenticatedException;
import com.board.post.service.PostService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PostController {
    private final PostService postService;
    public PostController(PostService postService){
        this.postService = postService;
    }

    @PostMapping("/posts")
    public ResponseEntity<PostDetailResponse> create(
            @Valid @RequestBody PostCreateRequest postCreateRequest,
            HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("LOGIN_MEMBER_ID") == null){
            throw new UnauthenticatedException("로그인이 필요합니다.");
        }

        Long memberId = (Long) session.getAttribute("LOGIN_MEMBER_ID");
        PostDetailResponse postDetailResponse = postService.createPost(memberId, postCreateRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(postDetailResponse);
    }

    @GetMapping("/posts")
    public ResponseEntity<List<PostListResponse>> readPosts(){
        List<PostListResponse> li = postService.readPosts();
        return ResponseEntity.ok(li);
    }

    @GetMapping("/posts/{postId}")
    public ResponseEntity<PostDetailResponse> readPost(@PathVariable("postId") Long postId,
                                                       HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("LOGIN_MEMBER_ID") == null){
            throw new UnauthenticatedException("로그인이 필요합니다.");
        }

        Long memberId = (Long) session.getAttribute("LOGIN_MEMBER_ID");
        PostDetailResponse postDetailResponse = postService.readPost(memberId, postId);
        return ResponseEntity.ok(postDetailResponse);
    }

    @PatchMapping("/posts/{postId}")
    public ResponseEntity<PostDetailResponse> updatePost(@PathVariable("postId") Long postId,
                                                         @Valid @RequestBody PostUpdateRequest postUpdateRequest,
                                                         HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("LOGIN_MEMBER_ID") == null){
            throw new UnauthenticatedException("로그인이 필요합니다.");
        }

        Long memberId = (Long) session.getAttribute("LOGIN_MEMBER_ID");
        PostDetailResponse postDetailResponse = postService.updatePost(postUpdateRequest, memberId, postId);
        return ResponseEntity.ok(postDetailResponse);
    }

    @DeleteMapping("/posts/{postId}")
    public ResponseEntity<Void> deletePost(@PathVariable("postId") Long postId, HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if(session == null || session.getAttribute("LOGIN_MEMBER_ID") == null){
            throw new UnauthenticatedException("로그인이 필요합니다.");
        }

        Long memberId = (Long) session.getAttribute("LOGIN_MEMBER_ID");
        postService.deletePost(memberId, postId);

        return ResponseEntity.noContent().build();
    }
}
