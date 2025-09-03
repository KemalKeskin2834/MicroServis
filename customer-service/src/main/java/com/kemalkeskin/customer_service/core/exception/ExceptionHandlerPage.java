package com.kemalkeskin.customer_service.core.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class ExceptionHandlerPage {

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetails exceptionHandler(BusinessException businessException){
        return new ProblemDetails(businessException.getMessage());
    }

    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetails exceptionHandler(NullPointerException nullPointerException){
        return new ProblemDetails(nullPointerException.getMessage());
    }


    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetails handleMethodArgumentNotValid(MethodArgumentNotValidException methodArgumentNotValidException){
        ValidationException validationException=new ValidationException();
        validationException.setMessage("VALIDATION.EXCEPTİON");

        validationException.setValidationErrors(new HashMap<String, String>());

        for (FieldError fieldError : methodArgumentNotValidException.getBindingResult().getFieldErrors()) {
            validationException.getValidationErrors().put(fieldError.getField(), fieldError.getDefaultMessage());

        }

        return validationException;


    }

}
