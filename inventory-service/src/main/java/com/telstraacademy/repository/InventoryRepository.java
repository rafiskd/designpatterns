package com.telstraacademy.repository;

import com.telstraacademy.entity.InventoryDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryRepository extends JpaRepository<InventoryDetails, Long> {

    List<InventoryDetails> findByInventoryNameAndInventoryId(String inventoryName, String inventoryIds);

    List<InventoryDetails> findByCurrentBookingId(String bookingId);
}
