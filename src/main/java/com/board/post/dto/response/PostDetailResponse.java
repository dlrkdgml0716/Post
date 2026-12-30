package com.board.post.dto.response;

import com.board.post.entity.Post;

import java.time.LocalDateTime;

public class PostDetailResponse {
    private Long memberId;
    private String author;
    private String title;
    private String content;
    private LocalDateTime updatedAt;

    public PostDetailResponse(Post post){
        this.memberId = post.getMember().getId();
        this.author = post.getMember().getName();
        this.title = post.getTitle();
        this.content = post.getContent();
        this.updatedAt = post.getUpdatedAt();
    }

    public Long getId(){return this.memberId;}
    public String getAuthor(){return this.author;}
    public String getTitle(){return this.title;}
    public String getContent(){return this.content;}
    public LocalDateTime getUpdatedAt(){return this.updatedAt;}
}
