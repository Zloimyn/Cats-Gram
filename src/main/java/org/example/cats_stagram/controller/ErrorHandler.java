package org.example.cats_stagram.controller;

import org.example.cats_stagram.execptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler
    public ErrorResponse errorParameter(final IncorrectParameterException e) {
        return new ErrorResponse("Ошибка с полем \"" + e.getParameter());
    }
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler
    public ErrorResponse errorEmail(final InvalidEmailException e) {
        return new ErrorResponse("Ошибка с email \"" + e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler
    public ErrorResponse errorUserNotFound(final UserNotFoundException e) {
        return new ErrorResponse("Ошибка user не найден \"" + e.getMessage());
    }
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler
    public ErrorResponse errorUserEmail(final UserAlreadyExistException e) {
        return new ErrorResponse("Ошибка user с таким email уже есть \"" + e.getMessage());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler
    public ErrorResponse errorPostNotFound(final PostNotFoundExcepton e) {
        return new ErrorResponse("Ошибка пост такой уже есть\"" + e.getMessage());
    }
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler
    public ErrorResponse errorProsto(final Throwable e) {
        return new ErrorResponse("Произошла непредвиденная ошибка \"" + e.getMessage());
    }
}
