package com.board.post.dto.response;

import com.board.post.entity.Post;

import java.time.LocalDateTime;

public class PostListResponse {
    private Long id;
    private Long memberId;
    private String title;
    private LocalDateTime updatedAt;

    public PostListResponse(Post post){
        this.id = post.getId();
        this.memberId = post.getMember().getId();
        this.title = post.getTitle();
        this.updatedAt = post.getUpdatedAt();
    }

    public Long getId(){return this.id;}
    public Long getMemberId(){return this.memberId;}
    public String getTitle(){return this.title;}
    public LocalDateTime getUpdatedAt(){return this.updatedAt;}
}
