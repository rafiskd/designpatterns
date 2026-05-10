package com.telstraacademy.service;

import com.telstraacademy.entity.InventoryDetails;
import com.telstraacademy.events.BookingCreatedEvent;
import com.telstraacademy.events.InventoryReservedEvent;
import com.telstraacademy.messaging.InventoryReserveProducer;
import com.telstraacademy.repository.InventoryRepository;
import com.telstraacademy.utils.enums.InventoryStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final InventoryReserveProducer inventoryReserveProducer;

    public InventoryService(InventoryRepository inventoryRepository,
    		InventoryReserveProducer inventoryReserveProducer) {
        this.inventoryReserveProducer = inventoryReserveProducer;
        this.inventoryRepository = inventoryRepository;
    }


    // Add service methods to manage inventory inventory

    public void handleBooking(BookingCreatedEvent event) {

        log.info("InventoryService :: Processing bookingCreated for bookingId {}", event.bookingId());

        // Fetch inventory inventories for the given inventory numbers
        List<InventoryDetails> inventories = inventoryRepository
                .findByInventoryNameAndInventoryId(event.inventoryName(), event.inventoryIds());

        // Check if all inventories are available
        boolean allAvailable = inventories.stream()
                .allMatch(s -> s.getStatus() == InventoryStatus.AVAILABLE);

        if (allAvailable) {
            // Update inventory status to LOCKED and set current booking ID
        	inventories.forEach(s -> {
                s.setStatus(InventoryStatus.LOCKED);
                s.setCurrentBookingId(event.bookingId());
            });
            inventoryRepository.saveAll(inventories);
            // Publish inventory reserved event
            inventoryReserveProducer
                    .publishInventoryReserveEvents(new InventoryReservedEvent(event.bookingId(), true, event.amount()));
            log.info("InventoryService:: invontory locked successfully for bookingId {}", event.bookingId());
        }else{
            log.warn("InventoryService:: invenotry locking failed for bookingId {}. Some inventories are not available.", event.bookingId());
            // Publish inventory reserved event with failure
            inventoryReserveProducer
                    .publishInventoryReserveEvents(new InventoryReservedEvent(event.bookingId(), false, event.amount()));
        }
    }

    public void releaseInventoryOnPaymentFailure(String bookingId) {
        log.info("inventoryService:: Releasing inventory for bookingId {}", bookingId);

        List<InventoryDetails> bookingInventories = inventoryRepository.findByCurrentBookingId(bookingId);

        bookingInventories.forEach(s -> {
            s.setStatus(InventoryStatus.AVAILABLE);
            s.setCurrentBookingId(null);
        });

        inventoryRepository.saveAll(bookingInventories);
        log.info("inventoryService:: inventory released successfully for bookingId {}", bookingId);

        //send failed event to downstream (booking-service)

        inventoryReserveProducer
                .publishInventoryReserveEvents(new InventoryReservedEvent(bookingId, false, 0));
    }
}
