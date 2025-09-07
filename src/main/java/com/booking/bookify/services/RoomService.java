package com.booking.bookify.services;

import com.booking.bookify.dtos.HotelDto;
import com.booking.bookify.dtos.RoomDto;

import java.util.List;

public interface RoomService {

    public RoomDto createRoom(Long hotelId, RoomDto room);

    public List<RoomDto> getRooms(Long hotelId);

    public RoomDto getRoomById(Long roomId);

    public void deleteRoom(Long roomId);

    public HotelDto updateHotel(HotelDto hotel, Long hotelId);

}
