package com.telstraacademy.service;

import com.telstraacademy.entity.OrderBooking;
import com.telstraacademy.events.BookingCreatedEvent;
import com.telstraacademy.messaging.BookingEventProducer;
import com.telstraacademy.repository.OrderBookingRepository;
import com.telstraacademy.request.BookingRequest;
import com.telstraacademy.response.BookingResponse;
import com.telstraacademy.utils.mapper.EntityToBookingResponseMapper;
import com.telstraacademy.utils.mapper.BookingRequestToEntityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class BookingService {

    private final OrderBookingRepository bookingRepository;

    private final BookingEventProducer bookingEventProducer;

    public BookingService(OrderBookingRepository bookingRepository, BookingEventProducer bookingEventProducer) {
        this.bookingEventProducer = bookingEventProducer;
        this.bookingRepository = bookingRepository;
    }

    /**
     * Reserves inventory for a given inventory and user.
     * Validates the request, maps it to an entity, persists it and returns a response DTO.
     *
     * @param request the inventory reservation request
     * @return inventoryReserveResponse containing reservation details
     * @throws IllegalArgumentException if the request is invalid
     */

    public BookingResponse bookInventory(BookingRequest request) {

        log.info("Booking inventory list for user {} for inventory Id {}", request.userId(), request.inventoryIds());

        // Map request -> entity
        var reservationEntity = BookingRequestToEntityMapper.map(request);

        // Persist and map to response
        var savedReservation = bookingRepository.save(reservationEntity);

        // Publish booking created event
        var bookingCreatedEvent = buildBookingCreateEvents(savedReservation);
        bookingEventProducer.publishBookingEvents(bookingCreatedEvent);

        var response = EntityToBookingResponseMapper.map(savedReservation);

        log.info("inventorys confirmed with reservation id {}", response.reservationId());
        return response;
    }

    private BookingCreatedEvent buildBookingCreateEvents(OrderBooking savedReservation) {
        return new BookingCreatedEvent(savedReservation.getBookingCode(), savedReservation.getUserId(), savedReservation.getInventoryName(), savedReservation.getInventoryIds(), savedReservation.getAmount(),savedReservation.getStatus());
    }


    public void handleBookingOnInventoryReservationFailure(String bookingId) {
        log.info("BookingService:: Handling booking failure for bookingId {}", bookingId);
        var bookingDetails=bookingRepository.findByBookingCode(bookingId);
        if(bookingDetails!=null){
            bookingDetails.setStatus("FAILED");
            var savedReservation = bookingRepository.save(bookingDetails);
            log.info("BookingService:: Booking marked as FAILED for bookingId {}", bookingId);
            //Publish booking Fail event
            var bookingCreatedEvent = buildBookingCreateEvents(savedReservation);
            //bookingEventProducer.publishBookingEvents(bookingCreatedEvent);
            log.info("BookingService:: Booking publish as FAILED for bookingId {}", bookingId);
        }else{
            log.warn("BookingService:: No booking found with bookingId {}", bookingId);
        }

    }
}
