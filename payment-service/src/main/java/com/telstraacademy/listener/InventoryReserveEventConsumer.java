package com.telstraacademy.listener;

import com.telstraacademy.events.InventoryReservedEvent;
import com.telstraacademy.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.telstraacademy.common.KafkaConfigProperties.PAYMENT_EVENT_GROUP;
import static com.telstraacademy.common.KafkaConfigProperties.INVENTORY_RESERVED_TOPIC;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryReserveEventConsumer {

    private final PaymentService paymentService;


    @KafkaListener(topics = INVENTORY_RESERVED_TOPIC, groupId = PAYMENT_EVENT_GROUP)
    public void consume(InventoryReservedEvent event) {
        try {
            log.info("Consumed InventoryReservedEvent for bookingId: {} and event {}", event.bookingId(), event);
            if(event.reserved()) {
                paymentService.processPayment(event);
            }else{
                log.info("skipping payment processing as inventory reservation failed for bookingId: {}", event.bookingId());
            }
        } catch (Exception e) {
            log.error("Error processing InventoryReservedEvent for bookingId {}: {}", event.bookingId(), e.getMessage());
        }
    }
}
