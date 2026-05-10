package com.telstraacademy.utils.mapper;

import com.telstraacademy.entity.OrderBooking;
import com.telstraacademy.request.BookingRequest;

import java.util.UUID;

public class BookingRequestToEntityMapper {

    public static OrderBooking map(BookingRequest request) {
        var reservationCode = UUID.randomUUID().toString().split("-")[0];
        OrderBooking booking = new OrderBooking();
        booking.setId(System.currentTimeMillis());
        booking.setInventoryName(request.inventoryName());
        booking.setBookingCode(reservationCode);
        booking.setInventoryIds(request.inventoryIds());
        booking.setUserId(request.userId());
        booking.setStatus("CONFIRMED");
        booking.setCreatedAt(java.time.Instant.now());
        booking.setAmount(request.amount());
        return booking;
    }
}
