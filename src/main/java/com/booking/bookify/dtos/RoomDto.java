package com.booking.bookify.dtos;

import com.booking.bookify.entities.Hotel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class RoomDto {

    private Long id;

    private Hotel hotel;

    private String type;

    private BigDecimal basePrice;

    private Integer totalCount;

    private Integer capacity;

    private List<String> images;

    private List<String> amenities;

}
