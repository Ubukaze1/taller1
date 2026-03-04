package com.Taller.PW.Taller1.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
@Getter
@Setter
public class ApiError {
    private String code;
    private String message;
    private Instant timestamp;
    private String path;

    public ApiError(String code, String message, Instant timestamp, String path) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
        this.path = path;
    }
}
