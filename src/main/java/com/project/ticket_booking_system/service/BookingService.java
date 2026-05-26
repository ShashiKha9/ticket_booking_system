package com.project.ticket_booking_system.service;

import com.project.ticket_booking_system.model.Booking;
import com.project.ticket_booking_system.model.Seat;
import com.project.ticket_booking_system.model.Show;
import com.project.ticket_booking_system.repository.BookingRepository;
import com.project.ticket_booking_system.repository.SeatRepository;
import com.project.ticket_booking_system.repository.ShowRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private SeatRepository seatRepository;

    private BookingRepository bookingRepository;

    private ShowRepository showRepository;

    private SeatService seatService;

    private final SeatLockService seatLockService;

    public BookingService(SeatRepository seatRepository, BookingRepository bookingRepository, ShowRepository showRepository, SeatService seatService, SeatLockService seatLockService) {
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
        this.seatService = seatService;
        this.seatLockService = seatLockService;
    }

    @Transactional
    public void bookSeat(List<Long> seatIds, Long showId, Long userId) {

        Show show = showRepository.findById(showId).orElseThrow(() -> new RuntimeException("Show not found"));

        List<Seat> seats = seatRepository.findAllById(seatIds);


        try {

            for (Seat seat : seats)
                if (!seatService.isSeatAvailable(seat.getSeatId(), showId, userId)) {
                    throw new RuntimeException("Already Booked");
                }
            seatLockService.lockSeats(seats, showId, userId);


            Booking booking = Booking.builder().
                    bookedSeats(seats).
                    show(show).
                    status("PENDING").
                    build();

            bookingRepository.save(booking);
        } finally {
//            seatLockService.unlockSeats(seats, showId, userId);

        }


    }

    @Transactional
    public void confirmBooking(Long bookingId, Long userId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus("CONFIRMED");
        bookingRepository.save(booking);

        // 🔓 release lock
        seatLockService.unlockSeats(
                booking.getBookedSeats(),
                booking.getShow().getShowId(),
                userId
        );
    }

    public Booking getBooking(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not Found"));

    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Transactional
    public void cancelBooking(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not Found"));

        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);

        // unlock seats
        seatLockService.unlockSeats(
                booking.getBookedSeats(),
                booking.getShow().getShowId(),
                userId
        );


    }


}
