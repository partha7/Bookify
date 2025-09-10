package com.booking.bookify.dtos.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class HotelSearchRequest {

    private LocalDate startDate;
    private LocalDate endDate;
    private String city;
    private Integer roomsCount;
    private Integer page = 0;
    private Integer size = 10;
}
