package com.booking.bookify.controllers;

import com.booking.bookify.dtos.HotelDto;
import com.booking.bookify.dtos.request.HotelSearchRequest;
import com.booking.bookify.dtos.response.HotelSearchInfoResponse;
import com.booking.bookify.services.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> getHotelsForCriteria(@RequestBody HotelSearchRequest hotelSearchRequest) {
        Page<HotelDto> hotels = hotelService.getHotelsWithAvailableInventory(hotelSearchRequest);
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelSearchInfoResponse> getHotelInfoById(@PathVariable Long hotelId) {
        HotelSearchInfoResponse hotelSearchInfo = hotelService.getHotelInfoById(hotelId);
        return ResponseEntity.ok(hotelSearchInfo);
    }
}
