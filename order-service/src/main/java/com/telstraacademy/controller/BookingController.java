package com.telstraacademy.controller;

import com.telstraacademy.request.BookingRequest;
import com.telstraacademy.response.BookingResponse;
import com.telstraacademy.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking-service")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Endpoint to handle inventory booking requests
    @PostMapping("/bookInventory")
    public ResponseEntity<?> bookInventory(@RequestBody BookingRequest request) {
        BookingResponse response = bookingService.bookInventory(request);
        return ResponseEntity.ok(response);
    }
}
