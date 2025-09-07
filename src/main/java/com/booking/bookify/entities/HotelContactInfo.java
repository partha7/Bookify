package com.booking.bookify.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class HotelContactInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String address;

    private String email;

    private String phoneNumber;

    @OneToOne(mappedBy = "contactInfo") //inverse side
    @JsonIgnore
    private Hotel hotel;
}
