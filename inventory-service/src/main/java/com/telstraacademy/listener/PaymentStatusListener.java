package com.telstraacademy.listener;

import com.telstraacademy.entity.InventoryDetails;
import com.telstraacademy.events.BookingPaymentEvent;
import com.telstraacademy.repository.InventoryRepository;
import com.telstraacademy.service.InventoryService;
import com.telstraacademy.utils.enums.InventoryStatus;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import static com.telstraacademy.common.KafkaConfigProperties.PAYMENT_EVENTS_TOPIC;

import java.util.List;

import static com.telstraacademy.common.KafkaConfigProperties.INVENTORY_EVENT_GROUP;

@Component
@Slf4j
public class PaymentStatusListener {


    private InventoryService service;
    
    private final InventoryRepository inventoryRepository;

    public PaymentStatusListener(InventoryService service,InventoryRepository inventoryRepository) {
        this.service = service;
        this.inventoryRepository = inventoryRepository;
    }

    @KafkaListener(topics = PAYMENT_EVENTS_TOPIC, groupId = INVENTORY_EVENT_GROUP)
    public void consumePaymentStatusEvents(BookingPaymentEvent event) {
     log.info("PaymentStatusListener:: Consuming Booking payment status event {}", event.bookingId());


     if(event.paymentCompleted()){
         log.info("Payment status  ssucceeded for bookingId: {}", event.bookingId());
         List<InventoryDetails> inventories = inventoryRepository
                 .findByCurrentBookingId(event.bookingId());
         // Update inventory status to RESERVED and set current booking ID
     	inventories.forEach(s -> {
             s.setStatus(InventoryStatus.RESERVED);
            // s.setCurrentBookingId(event.bookingId());
         });
     	inventoryRepository.saveAll(inventories);
     }else{
         log.info("Payment failed for bookingId: {}, releasing inventorys.", event.bookingId());
         service.releaseInventoryOnPaymentFailure(event.bookingId());
     }

    }
}
