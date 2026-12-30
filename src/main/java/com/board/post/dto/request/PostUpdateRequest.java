package com.board.post.dto.request;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.AssertTrue;

public class PostUpdateRequest {
    @Size(max = 30, message = "제목은 최대 30자 이하여야 합니다.")
    private String title;
    @Size(max = 1500, message = "제목은 최대 1500자 이하여야 합니다.")
    private String content;

    @AssertTrue(message = "제목은 공백일 수 없습니다.")
    public boolean isTitleValid(){
        return title == null || !title.isBlank();
    }
    @AssertTrue(message = "내용은 공백일 수 없습니다.")
    public boolean isContentValid(){
        return content == null || !content.isBlank();
    }
    @AssertTrue(message = "수정할 내용을 입력해주세요.")
    public boolean isUpdateRequested(){
        return title != null || content != null;
    }


    public String getTitle(){return this.title;}
    public String getContent(){return this.content;}
}
