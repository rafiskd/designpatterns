package com.telstraacademy.listener;

import com.telstraacademy.common.KafkaConfigProperties;
import com.telstraacademy.events.BookingCreatedEvent;
import com.telstraacademy.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.telstraacademy.common.KafkaConfigProperties.ORDER_BOOKING_EVENTS_TOPIC;
import static com.telstraacademy.common.KafkaConfigProperties.INVENTORY_EVENT_GROUP;

@Component
@Slf4j
public class InventoryListener {


    private final InventoryService inventoryService;

    public InventoryListener(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = ORDER_BOOKING_EVENTS_TOPIC, groupId = INVENTORY_EVENT_GROUP)
    public void consumeBookingEvents(BookingCreatedEvent event) {
        // Logic to update inventory inventory based on order booking event
        log.info("InventoryListener:: Consuming bookingCreated event for bookingId {}", event.bookingId());
        inventoryService.handleBooking(event);
    }
}
