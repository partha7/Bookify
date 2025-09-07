package com.booking.bookify.services;

import com.booking.bookify.dtos.HotelDto;

public interface HotelService {

    public HotelDto createHotel(HotelDto hotelDto);

    public HotelDto findHotelById(Long id);

    public HotelDto updateHotel(Long id, HotelDto hotelDto);

    public void deleteHotelById(Long hotelId);
}
