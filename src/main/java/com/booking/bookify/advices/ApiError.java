package com.booking.bookify.advices;

import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
@Builder
public class ApiError {

    private String message;
    private HttpStatus status;
    private List<String> subErrors;

}
