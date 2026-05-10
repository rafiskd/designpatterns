package com.telstraacademy.repository;
import com.telstraacademy.entity.OrderBooking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderBookingRepository extends JpaRepository<OrderBooking, Long> {
	OrderBooking findByBookingCode(String bookingId);
}
