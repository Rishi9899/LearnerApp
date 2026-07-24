package com.example.demo.exception;
import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponseDto {

    private int code;
    private String message;
    private LocalDateTime timestamp;
    private List<String> stackTrace;

    public ErrorResponseDto(int code, String message, List<String> stackTrace) {
        this.code = code;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.stackTrace = stackTrace;
    }

    // getters/setters
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public List<String> getStackTrace() { return stackTrace; }
    public void setStackTrace(List<String> stackTrace) { this.stackTrace = stackTrace; }
}