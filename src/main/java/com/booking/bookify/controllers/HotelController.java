package com.booking.bookify.controllers;

import com.booking.bookify.dtos.HotelDto;
import com.booking.bookify.services.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotel")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelDto> createHotel(@RequestBody HotelDto dto) {
        HotelDto hotelDto = hotelService.createHotel(dto);
        return new ResponseEntity<>(hotelDto, HttpStatus.CREATED);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDto> findHotelById(@PathVariable Long hotelId) {
        HotelDto hotel = hotelService.findHotelById(hotelId);
        return ResponseEntity.ok(hotel);
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDto> updateHotel(@PathVariable Long hotelId, HotelDto hotelDto) {
        HotelDto hotel = hotelService.updateHotel(hotelId, hotelDto);
        return ResponseEntity.ok(hotel);
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long hotelId) {
         hotelService.deleteHotelById(hotelId);
        return ResponseEntity.noContent().build();
    }

}
