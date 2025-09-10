package com.booking.bookify.services;

import com.booking.bookify.dtos.HotelDto;
import com.booking.bookify.dtos.request.HotelSearchRequest;
import com.booking.bookify.dtos.response.HotelSearchInfoResponse;
import org.springframework.data.domain.Page;

public interface HotelService {

    public HotelDto createHotel(HotelDto hotelDto);

    public HotelDto findHotelById(Long id);

    public HotelDto updateHotel(Long id, HotelDto hotelDto);

    public void deleteHotelById(Long hotelId);

    public Page<HotelDto> getHotelsWithAvailableInventory(HotelSearchRequest hotelSearchRequest);

    HotelSearchInfoResponse getHotelInfoById(Long hotelId);
}
