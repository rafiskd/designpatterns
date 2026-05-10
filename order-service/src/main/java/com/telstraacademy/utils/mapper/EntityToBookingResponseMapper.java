package com.telstraacademy.utils.mapper;

import com.telstraacademy.entity.OrderBooking;
import com.telstraacademy.response.BookingResponse;

public class EntityToBookingResponseMapper {

    public static BookingResponse map(OrderBooking booking) {
        return new BookingResponse(booking.getBookingCode(),
                booking.getStatus());
    }
}
