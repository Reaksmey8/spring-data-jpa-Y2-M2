package co.istad.springmvcy2.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@Builder
public class RestErrorResponse<T> {

    private String message;
    private Integer status;
    private LocalDateTime timestamp;
    private T detail;

}
