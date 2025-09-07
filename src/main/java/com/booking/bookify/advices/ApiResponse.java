package com.booking.bookify.advices;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ApiResponse<T> {

    private final LocalDateTime timestamp;

    private T data;

    private ApiError error;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(ApiError error) {
        this.error = error;
        this.timestamp = LocalDateTime.now();
    }
}
