package tn.esprit.boukarimohamedraed4iet_i4.WebController.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tn.esprit.boukarimohamedraed4iet_i4.Exception.ResourceNotFoundException;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> erreurs = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> erreurs.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(erreurs);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) { return ResponseEntity.status(404).body(ex.getMessage()); }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBusinessRule(IllegalArgumentException ex) { return ResponseEntity.badRequest().body(ex.getMessage()); }
}
