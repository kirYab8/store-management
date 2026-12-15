package org.example.storemanagement.web;

import lombok.extern.slf4j.Slf4j;
import org.example.storemanagement.product.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponseDto> handleGenericException(
          Exception e
  ) {
    log.error("Handle exception", e);

    ErrorResponseDto error = new ErrorResponseDto(
            "Internal server error",
            e.getMessage(),
            LocalDateTime.now()
    );

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(error);
  }

  @ExceptionHandler(ProductNotFoundException.class)
  public ResponseEntity<ErrorResponseDto> handleProductNotFoundException (
          ProductNotFoundException e
  ) {
    log.error("Handle productNotFoundException", e);

    ErrorResponseDto error = new ErrorResponseDto(
            "Product not found",
            e.getMessage(),
            LocalDateTime.now()
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(error);
  }

  @ExceptionHandler(exception = {
          MethodArgumentNotValidException.class,
          IllegalArgumentException.class
  })
  public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException (
          Exception e
  ) {
    log.error("Handle badRequest");

    ErrorResponseDto error = new ErrorResponseDto(
            "Bad request",
            e.getMessage(),
            LocalDateTime.now()
    );

    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(error);
  }
}
