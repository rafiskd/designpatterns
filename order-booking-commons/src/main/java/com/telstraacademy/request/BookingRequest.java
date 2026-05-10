package com.telstraacademy.request;

import java.time.Instant;
import java.util.List;

public record BookingRequest(String reservationId, String inventoryName,
                             String inventoryIds, String userId,
                             Instant timestamp,long amount) {
}
