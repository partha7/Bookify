package com.booking.bookify.entities;

import jakarta.persistence.*;

@Entity
public class HotelContactInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String address;
    private String email;
    private String phoneNumber;
    @OneToOne(mappedBy = "contactInfo") //inverse side
    private Hotel hotel;
}
