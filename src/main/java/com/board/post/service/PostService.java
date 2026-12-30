package com.board.post.service;

import com.board.member.entity.Member;
import com.board.member.repository.MemberRepository;
import com.board.post.dto.request.PostCreateRequest;
import com.board.post.dto.request.PostUpdateRequest;
import com.board.post.dto.response.PostDetailResponse;
import com.board.post.dto.response.PostListResponse;
import com.board.post.entity.Post;
import com.board.post.exception.PostAccessDeniedException;
import com.board.post.exception.PostNotFoundException;
import com.board.post.exception.UnauthenticatedException;
import com.board.post.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final MemberRepository memberRepository;
    public PostService(PostRepository postRepository, MemberRepository memberRepository){
        this.postRepository = postRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public PostDetailResponse createPost(Long memberId, PostCreateRequest postCreateRequest){
        Optional<Member> member = memberRepository.findById(memberId);
        if(member.isEmpty()){
            throw new UnauthenticatedException("존재하지 않는 회원입니다.");
        }

        Member writer = member.get();
        Post post = new Post(writer, postCreateRequest.getTitle(), postCreateRequest.getContent());
        Post savedPost = postRepository.save(post);

        return new PostDetailResponse(savedPost);
    }

    @Transactional(readOnly = true)
    public PostDetailResponse readPost(Long memberId, Long postId){
        if(!memberRepository.existsById(memberId)){
            throw new UnauthenticatedException("존재하지 않는 회원입니다.");
        }

        Optional<Post> post = postRepository.findById(postId);
        if(post.isEmpty()){
            throw new PostNotFoundException("조회할 수 없는 게시물입니다.");
        }

        Post targetPost = post.get();
        return new PostDetailResponse(targetPost);
    }

    @Transactional(readOnly = true)
    public List<PostListResponse> readPosts(){
        List<Post> posts = postRepository.findAll();
        List<PostListResponse> responses = new ArrayList<>();

        for(Post post : posts){
            responses.add(new PostListResponse(post));
        }
        return responses;
    }

    @Transactional
    public PostDetailResponse updatePost(PostUpdateRequest postUpdateRequest, Long memberId, Long postId){
        Optional<Post> post = postRepository.findById(postId);
        if(post.isEmpty()){
            throw new PostNotFoundException("조회할 수 없는 게시물입니다.");
        }

        Post target = post.get();
        if(!target.getMember().getId().equals(memberId)){
            throw new PostAccessDeniedException("작성자가 아닙니다.");
        }

        target.update(postUpdateRequest.getTitle(), postUpdateRequest.getContent());
        return new PostDetailResponse(target);
    }

    @Transactional
    public void deletePost(Long memberId, Long postId){
        Optional<Post> post = postRepository.findById(postId);
        if(post.isEmpty()){
            throw new PostNotFoundException("조회할 수 없는 게시물입니다.");
        }

        Post target = post.get();
        if(!target.getMember().getId().equals(memberId)){
            throw new PostAccessDeniedException("작성자가 아닙니다.");
        }

        postRepository.delete(target);
    }
}
