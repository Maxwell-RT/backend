package com.Gato.backend.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Convierte las excepciones de los servicios en respuestas JSON con el
// código HTTP correcto, en vez de que todo salga como 500.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Datos inválidos: correo/RUT ya registrado, nombre vacío, precio <= 0...
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> datosInvalidos(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
    }

    // Correo o contraseña incorrectos en /api/auth/login
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, String>> credencialesInvalidas(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Correo o contraseña incorrectos"));
    }

    // "Producto no encontrado por id", "Usuario no encontrado", etc.
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> noEncontrado(RuntimeException e) {
        String mensaje = e.getMessage() == null ? "Error interno" : e.getMessage();
        HttpStatus estado = mensaje.contains("no encontrado") ? HttpStatus.NOT_FOUND : HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseEntity.status(estado).body(Map.of("error", mensaje));
    }
}
