package com.booking.bookify.entities;

import com.booking.bookify.entities.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "booking",
        uniqueConstraints = @UniqueConstraint(
                name = "hotel_user",
                columnNames = {"hotel_id", "user_id"}
        ))
public class Booking {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
        @JoinColumn(name = "hotel_id", referencedColumnName = "id")
        private Hotel hotel;

        @ManyToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "room_id", referencedColumnName = "id")
        private Room room;

        @ManyToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "user_id", referencedColumnName = "id")
        private User user;

        @Column(nullable = false)
        private Integer roomsCount;

        @Column(nullable = false)
        private LocalDate checkInDate;

        @Column(nullable = false)
        private LocalDate checkOutDate;

        @OneToOne(cascade = CascadeType.ALL)
        @JoinColumn(name = "payment_id", referencedColumnName = "id")
        private Payment payment;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private BookingStatus bookingStatus;

        @CreationTimestamp
        private LocalDateTime createdAt;

        @UpdateTimestamp
        private LocalDateTime updatedAt;

        @ManyToMany
        @JoinTable(name = "booking_guest",
        joinColumns = @JoinColumn(name = "booking_id"),
        inverseJoinColumns = @JoinColumn(name = "guest_id"))
        private Set<Guest> guests;
}
