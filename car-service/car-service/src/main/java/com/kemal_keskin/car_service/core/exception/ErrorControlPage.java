package com.kemal_keskin.car_service.core.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class ErrorControlPage {


    @ExceptionHandler()
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public MyProblemDetails myProblemDetails(BusinessException businessException){
        MyProblemDetails problemDetails=new MyProblemDetails(businessException.getMessage());
        return problemDetails;
    }

    @ExceptionHandler()
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public MyProblemDetails validationErrorsHandler(MethodArgumentNotValidException validException){
       ValidationErrors validationErrors=new ValidationErrors();
       validationErrors.setMessage("Validation Errors: ");

       validationErrors.setErrors(new HashMap<String,String>());
        for (FieldError fieldError : validException.getBindingResult().getFieldErrors()) {
            validationErrors.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());

        }

        return validationErrors;
    }


}
