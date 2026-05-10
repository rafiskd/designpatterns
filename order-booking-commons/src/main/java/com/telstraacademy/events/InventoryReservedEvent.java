package com.telstraacademy.events;

public record InventoryReservedEvent(String bookingId, boolean reserved, long amount) {}