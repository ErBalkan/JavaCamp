package com.erbalkan.core.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
// @ControllerAdvice sayesinde bu sınıf tüm controller’larda oluşan hataları dinler.
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class) // @ExceptionHandler(Exception.class): Bu metod, tüm Exception türündeki hataları yakalar.
    // @ExceptionHandler ile hangi tip hataları yakalayacağını belirtiyoruz.
    // Böylece hata yönetimini merkezi hale getiriyoruz.
    public ResponseEntity<ErrorResponse> handleAllExceptions(Exception ex){
        // ResponseEntity<ErrorResponse>: Artık JSON formatında ErrorResponse nesnesi döndürüyoruz.
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    // Sadece IllegalArgumentException hatalarını yakalar.
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        ErrorResponse error = new ErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        // HTTP durumu 400 Bad Request olarak döner, çünkü genellikle istemciden gelen yanlış parametre anlamına gelir.
        // ErrorResponse ile yine JSON formatında bilgi döner.
    }


    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorResponse> handleNullPointerException(NullPointerException ex) {
        ErrorResponse error = new ErrorResponse("Bir nesne null değer içeriyor!", HttpStatus.INTERNAL_SERVER_ERROR.value());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

