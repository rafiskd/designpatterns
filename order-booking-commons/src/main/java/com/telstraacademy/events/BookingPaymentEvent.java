package com.telstraacademy.events;

public record BookingPaymentEvent(String bookingId, boolean paymentCompleted, long amount) {
}
