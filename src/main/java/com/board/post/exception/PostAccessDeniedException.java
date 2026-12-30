package com.board.post.exception;

public class PostAccessDeniedException extends RuntimeException{
    public PostAccessDeniedException(String message){
        super(message);
    }
}
