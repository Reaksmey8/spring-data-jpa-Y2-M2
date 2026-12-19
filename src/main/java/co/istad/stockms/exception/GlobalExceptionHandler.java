package co.istad.stockms.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException e){

        List<Map<String, Object>> error = new ArrayList<>();

        e.getFieldErrors().forEach(fieldError -> {
            Map<String, Object> map = new HashMap<>();
            map.put("Files: ", fieldError.getField());
            map.put("Reason", fieldError.getDefaultMessage());
            error.add(map);
        });

        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Request content is invalid"
        );
        pd.setProperty("errors: ", error);

        return pd;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e){
        log.error("Response status exception occurred");
        log.error("Status: {}", e.getStatusCode());
        log.error("Reason: {}", e.getReason());

        RestErrorResponse<?> response = RestErrorResponse.builder()
                .message("Business logic error, please check")
                .status(e.getStatusCode().value())
                .timestamp(LocalDateTime.now())
                .details(e.getReason())
                .build();

        return ResponseEntity.status(e.getStatusCode()).body(response);
    }

}
