package com.booking.bookify.repositories;

import com.booking.bookify.entities.Hotel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    @Query(value = """
            SELECT h.*
            FROM hotel h
            JOIN inventory i
            ON h.id = i.hotel_id
            WHERE
            i.city = :city AND
            i.date BETWEEN :startDate AND :endDate AND
            (i.total_count - i.booked_count) >= :roomsCount
            GROUP BY h.id, i.room_id
            HAVING COUNT(DISTINCT i.date) = :dateCount;
           \s""", nativeQuery = true)
    Page<Hotel> findHotelsWithAvailableInventory(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("city") String city,
            @Param("roomsCount") Integer roomsCount,
            @Param("dateCount") Long dateCount,
            Pageable pageable);
}

/*
* SELECT DISTINCT i.hotel
            FROM Inventory i
            WHERE i.city = :city
                AND i.date BETWEEN :startDate AND :endDate
                AND i.closed = false
                AND (i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
           GROUP BY i.hotel, i.room
           HAVING COUNT(i.date) = :dateCount
            * */
