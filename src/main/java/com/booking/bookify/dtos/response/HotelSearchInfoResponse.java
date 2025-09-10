package com.booking.bookify.dtos.response;

import com.booking.bookify.dtos.HotelDto;
import com.booking.bookify.dtos.RoomDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class HotelSearchInfoResponse {
    private HotelDto hotel;
    List<RoomDto> rooms;
}
