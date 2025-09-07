package com.booking.bookify.dtos;

import com.booking.bookify.entities.HotelContactInfo;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

public class HotelDto {

    private Long id;

    private String name;

    private String city;

    private HotelContactInfo contactInfo;

    private List<String> images;

    private List<String> amenities;

    private Boolean status;

}
