package com.booking.bookify.services;

import com.booking.bookify.dtos.HotelDto;
import com.booking.bookify.dtos.RoomDto;
import com.booking.bookify.entities.Hotel;
import com.booking.bookify.entities.Room;
import com.booking.bookify.exceptions.ResourceNotFoundException;
import com.booking.bookify.repositories.HotelRepository;
import com.booking.bookify.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;


    @Transactional
    @Override
    public RoomDto createRoom(Long hotelId, RoomDto roomDto) {
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id "+hotelId));
        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);
        inventoryService.initializeInventoryForAnYear(room);
        room = roomRepository.save(room);

        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public List<RoomDto> getRooms(Long hotelId) {
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id "+hotelId));

        return hotel.getRooms()
                .stream()
                .map((element) -> modelMapper.map(element, RoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with ID: "+roomId));
        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public void deleteRoom(Long roomId) {
//        Room room = roomRepository
//                .findById(roomId)
//                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: "+ roomId));
//        inventoryService.deleteInventoryByRoom(room);
        roomRepository.deleteById(roomId);
    }

    @Override
    public HotelDto updateHotel(HotelDto hotel, Long hotelId) {
        return null;
    }
}
