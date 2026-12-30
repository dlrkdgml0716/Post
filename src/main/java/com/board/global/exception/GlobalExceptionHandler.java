package com.board.global.exception;

import com.board.member.exception.DuplicateLoginIdException;
import com.board.member.exception.LoginFailedException;
import com.board.global.dto.ErrorResponse;
import com.board.member.exception.LogoutFailedException;
import com.board.post.exception.PostAccessDeniedException;
import com.board.post.exception.PostNotFoundException;
import com.board.post.exception.UnauthenticatedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateLoginIdException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateLoginId(
            DuplicateLoginIdException e) {

        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "DUPLICATE_LOGIN_ID"
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException e) {

        String message = e.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        ErrorResponse errorResponse = new ErrorResponse(message, "VALIDATION_FAILED");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(LoginFailedException.class)
    public ResponseEntity<ErrorResponse> handleLoginFailed(
            LoginFailedException e) {

        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "LOGIN_FAILED"
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

    @ExceptionHandler(LogoutFailedException.class)
    public ResponseEntity<ErrorResponse> handleLogoutFailed(
            LogoutFailedException e) {

        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "LOGOUT_FAILED"
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

    @ExceptionHandler(PostAccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handlePostAccessDenied(
            PostAccessDeniedException e) {

        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "POST_ACCESS_DENIED"
        );

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorResponse);
    }

    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePostNotFound(
            PostNotFoundException e) {

        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "POST_NOT_FOUND"
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(UnauthenticatedException.class)
    public ResponseEntity<ErrorResponse> handleUnauthenticated(
            UnauthenticatedException e) {

        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "UNAUTHENTICATED"
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }
}