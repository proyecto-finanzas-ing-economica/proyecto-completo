package com.upc.creditovehicular.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(RecursoNoEncontradoException.class)
  public ResponseEntity<ErrorResponse> noEncontrado(RecursoNoEncontradoException ex, HttpServletRequest request) {
    return construir(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI());
  }
  @ExceptionHandler(ReglaNegocioException.class)
  public ResponseEntity<ErrorResponse> negocio(ReglaNegocioException ex, HttpServletRequest request) {
    return construir(HttpStatus.CONFLICT, ex.getMessage(), request.getRequestURI());
  }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> validacion(MethodArgumentNotValidException ex, HttpServletRequest request) {
    String message = ex.getBindingResult().getFieldErrors().stream().map(e -> e.getField() + ": " + e.getDefaultMessage()).collect(Collectors.joining("; "));
    return construir(HttpStatus.BAD_REQUEST, message, request.getRequestURI());
  }
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> general(Exception ex, HttpServletRequest request) {
    return construir(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), request.getRequestURI());
  }
  private ResponseEntity<ErrorResponse> construir(HttpStatus status, String message, String path) {
    return ResponseEntity.status(status).body(new ErrorResponse(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, path));
  }
}
