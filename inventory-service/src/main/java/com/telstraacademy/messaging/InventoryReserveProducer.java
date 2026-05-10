package com.telstraacademy.messaging;


import com.telstraacademy.events.InventoryReservedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import static com.telstraacademy.common.KafkaConfigProperties.INVENTORY_RESERVED_TOPIC;

@Component
@Slf4j
public class InventoryReserveProducer {

    private KafkaTemplate<String, InventoryReservedEvent> template;

    public InventoryReserveProducer(KafkaTemplate<String, InventoryReservedEvent> template) {
        this.template = template;
    }

    public void publishInventoryReserveEvents(InventoryReservedEvent reservedEvent) {
        try {
            log.info("InventoryReserveProducer:: Publishing inventoryReserved event for bookingId {}", reservedEvent.bookingId());
            template.send(INVENTORY_RESERVED_TOPIC,reservedEvent.bookingId(), reservedEvent);
        } catch (Exception e) {
            log.error("InventoryReserveProducer:: Error while publishing inventoryReserved event for bookingId {}: {}", reservedEvent.bookingId(), e.getMessage());
        }
    }
}
