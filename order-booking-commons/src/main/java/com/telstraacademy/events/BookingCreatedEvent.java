package com.telstraacademy.events;

import java.util.List;

public record BookingCreatedEvent(String bookingId, String userId, String inventoryName, String inventoryIds, long amount,String status) {}