package com.telstraacademy;

import com.telstraacademy.events.InventoryReservedEvent;
import com.telstraacademy.service.BookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.telstraacademy.common.KafkaConfigProperties.ORDER_BOOKING_GROUP;
import static com.telstraacademy.common.KafkaConfigProperties.INVENTORY_RESERVED_TOPIC;;

@Component
@Slf4j
public class OrderBookingListener {


    private BookingService service;

    public OrderBookingListener(BookingService service) {
        this.service = service;
    }

    @KafkaListener(topics = INVENTORY_RESERVED_TOPIC, groupId = ORDER_BOOKING_GROUP)
    public void consumeInventoryReserveEvents(InventoryReservedEvent event){

        log.info("OrderBookingListener:: Consuming inventoryReserved event");

        if(event.reserved()){
            log.info("Booking process completed for bookingId: {}", event.bookingId());
        }else{
            //rollback
            log.info("inventory reservation failed for bookingId: {}", event.bookingId());
            service.handleBookingOnInventoryReservationFailure(event.bookingId());
        }

    }
}
