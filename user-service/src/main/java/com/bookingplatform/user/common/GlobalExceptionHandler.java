package com.bookingplatform.user.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
//Extending ResponseEntityExceptionHandler makes @Valid failures return a 400 in the same JSON format.
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(EmailAlreadyExistsException.class)
    // ProblemDetail: Spring's standard (RFC 7807) JSON format for sending API error responses.
    public ProblemDetail handleEmailExists(EmailAlreadyExistsException ex){
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        pd.setTitle("EMAIL_ALREADY_EXISTS");
        return pd;
    }
}
