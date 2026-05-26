package com.project.ticket_booking_system.controller;

import com.project.ticket_booking_system.model.Booking;
import com.project.ticket_booking_system.request.BookingRequest;
import com.project.ticket_booking_system.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping("/book")
    public ResponseEntity<String> createBooking(@RequestBody BookingRequest request) {
        bookingService.bookSeat(request.getSeatIds(), request.getShowId(),request.getUserId());

        return ResponseEntity.ok("Booking successful");

    }

    @GetMapping("/{bookingId}")
    public Booking fetchBooking(@PathVariable Long bookingId) {
        return bookingService.getBooking(bookingId);

    }

    @GetMapping()
    public List<Booking> fetchAllBookings() {
        return bookingService.getAllBookings();

    }

    @GetMapping("/{bookingId}/cancel/{userId}")
    public ResponseEntity<String> removeBooking(@PathVariable Long bookingId,@PathVariable Long userId) {
        bookingService.cancelBooking(bookingId,userId);

        return ResponseEntity.ok("Booking Cancelled");
    }
}
