package co.istad.springmvcy2.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalHandlerException {

        @ExceptionHandler(ResponseStatusException.class)
        public ResponseEntity<?> handlerResponseException(ResponseStatusException e){
            log.error("Response status exception occurred!!");
            log.error("Status: {}", e.getStatusCode());
            log.error("Reason: {}", e.getReason());

            RestErrorResponse<?> response = RestErrorResponse.builder()
                    .message("Business logic error, Please check!!")
                    .status(e.getStatusCode().value())
                    .timestamp(LocalDateTime.now())
                    .detail(e.getReason())
                    .build();

            return ResponseEntity.status(e.getStatusCode()).body(response);
        }

        // Handle the MethodArgsNotValid
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException e) {

        List<Map<String, String>> errors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> Map.of(
                        "field", err.getField(),
                        "message", String.valueOf(err.getDefaultMessage())))
                .toList();

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", "Request data is invalid");
        body.put("status", 400);
        body.put("timestamp", Instant.now().toString());
        body.put("errors", errors);
        return ResponseEntity.badRequest().body(body);
    }
}
