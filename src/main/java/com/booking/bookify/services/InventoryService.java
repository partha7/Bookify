package com.booking.bookify.services;

import com.booking.bookify.entities.Room;

public interface InventoryService {

    public void initializeInventoryForAnYear(Room room);

    public void deleteInventoryByRoom(Room room);
}
