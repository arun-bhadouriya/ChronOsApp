package org.capstone.chronosapp.userService.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1️⃣ Duplicate user
    @ExceptionHandler(DuplicateUserException.class)
    public ResponseEntity<Map<Integer, String>> handleDuplicateUser(DuplicateUserException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of(409, ex.getMessage()));
    }

    // 2️⃣ Resource not found
//    @ExceptionHandler(JobNotFoundException.class)
//    public ResponseEntity<Map<Integer, String>> handleJobNotFound(JobNotFoundException ex) {
//        return ResponseEntity
//                .status(HttpStatus.NOT_FOUND)
//                .body(Map.of(404, ex.getMessage()));
//    }

//    // 3️⃣ Unauthorized (login failures)
//    @ExceptionHandler(UnauthorizedException.class)
//    public ResponseEntity<ApiError> handleUnauthorized(UnauthorizedException ex) {
//        return ResponseEntity
//                .status(HttpStatus.UNAUTHORIZED)
//                .body(new ApiError(401, ex.getMessage()));
//    }

    // 4️⃣ Forbidden (access control)
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<Integer, String>> handleAccessDenied(AccessDeniedException ex) {
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(Map.of(403, ex.getMessage()));
    }

    // 5️⃣ Catch-all (VERY IMPORTANT)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<Integer, String>> handleGeneric(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(500, "Something went wrong"));
    }

    @ExceptionHandler(InvalidUserFoundException.class)
    public ResponseEntity<Map<Integer, String>> handleInvalidUserFound(InvalidUserFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(401, ex.getMessage()));
    }

    @ExceptionHandler(JobNotFoundException.class)
    public ResponseEntity<Map<Integer, String>> handleJobNotFoundException(JobNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(404, ex.getMessage()));
    }
}