package com.booking.bookify.repositories;

import com.booking.bookify.entities.Inventory;
import com.booking.bookify.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    public void deleteByRoom(Room room);
}
