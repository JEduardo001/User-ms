package com.noteGestor.ms.user_ms.exception;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.noteGestor.ms.user_ms.dto.DtoResponseApi;
import com.noteGestor.ms.user_ms.exception.customException.ExceptionNotUserFound;
import com.noteGestor.ms.user_ms.exception.customException.ExceptionUserUsernameAlreadyExist;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@ControllerAdvice
public class GlobalException {


    @ExceptionHandler(ExceptionNotUserFound.class)
    public ResponseEntity<Object> ExceptionNotUserFound(ExceptionNotUserFound ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                DtoResponseApi.builder()
                        .status(HttpStatus.NOT_FOUND.value())
                        .message("User not found").build()
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> ConstraintViolationException(ConstraintViolationException ex) {
        return ResponseEntity.badRequest().body(
                DtoResponseApi.builder()
                        .status((HttpStatus.BAD_REQUEST.value()))
                        .message(ex.getMessage())
                        .build()
        );
    }


    @ExceptionHandler(MissingPathVariableException.class)
    public ResponseEntity<Object> MissingPathVariableException(MissingPathVariableException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                DtoResponseApi.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .message("Bad params").build()
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> HttpMessageNotReadableException(HttpMessageNotReadableException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                DtoResponseApi.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .message("Bad body data").build()
        );
    }

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<Object> handleWebClient(WebClientResponseException ex) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        String body = ex.getResponseBodyAsString();

        int status = ex.getRawStatusCode();

        DtoResponseApi<Object> response = mapper.readValue(body, DtoResponseApi.class);

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(ExceptionUserUsernameAlreadyExist.class)
    public ResponseEntity<Object> ExceptionUserUsernameAlreadyExist(ExceptionUserUsernameAlreadyExist ex) throws JsonProcessingException {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                DtoResponseApi.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .message("username already in use").build()
        );
    }
}
