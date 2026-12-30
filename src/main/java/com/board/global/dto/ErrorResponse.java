package com.board.global.dto;

public class ErrorResponse {
    private String message;
    private String code;

    public ErrorResponse(String message, String code){
        this.message = message;
        this.code = code;
    }

    public String getMessage(){
        return this.message;
    }
    public String getCode(){
        return this.code;
    }
}
