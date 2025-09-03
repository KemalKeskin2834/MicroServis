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
        ProblemDetails problemDetails=new ProblemDetails(businessException.getMessage());
        return problemDetails;
    }


    @ExceptionHandler
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetails handleMethodArgumentNotValid(MethodArgumentNotValidException methodArgumentNotValidException){
        ValidationErrors validationErrors=new ValidationErrors("VALİDATİON.EXCEPTİONS");
        validationErrors.setErrors(new HashMap<String,String>());

        for (FieldError fieldError : methodArgumentNotValidException.getBindingResult().getFieldErrors()) {
            validationErrors.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());

        }

        return validationErrors;


    }

}
