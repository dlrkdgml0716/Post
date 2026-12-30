package com.board.post.dto.request;

import com.board.post.entity.Post;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PostCreateRequest {
    @NotBlank(message = "제목을 입력해주세요.")
    @Size(max = 30, message = "제목은 최대 30자 이하여야 합니다.")
    private String title;
    @NotBlank(message = "내용을 입력해주세요.")
    @Size(max = 1500, message = "내용은 최대 1500자 이하여야 합니다.")
    private String content;

    public String getTitle(){return this.title;}
    public String getContent(){return this.content;}
}
