package com.project.ticket_booking_system.service;
import com.project.ticket_booking_system.model.Seat;
import com.project.ticket_booking_system.model.Show;
import com.project.ticket_booking_system.repository.BookingRepository;
import com.project.ticket_booking_system.repository.SeatRepository;
import com.project.ticket_booking_system.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {



    private final SeatRepository seatRepository;

    private final BookingRepository bookingRepository;

    private final ShowRepository showRepository;

    private final SeatLockService seatLockService;

    public SeatService(SeatRepository seatRepository,BookingRepository bookingRepository,ShowRepository showRepository,SeatLockService seatLockService) {
        this.seatRepository=seatRepository;
        this.bookingRepository=bookingRepository;
        this.showRepository=showRepository;
        this.seatLockService=seatLockService;
    }

    public List<Seat> getSeatsByShow(Long showId){
       return seatRepository.findAll();

    }

    public List<Seat> getAvailableSeats(Long showId,Long userId){
        return getSeatsByShow(showId).stream().
                filter(seat -> isSeatAvailable(seat.getSeatId(),showId,userId)).toList();

    }

    public boolean isSeatAvailable(Long seatId, Long showId,Long userId) {
        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));
        if (seatLockService.isLocked(seatId, showId)
                && !seatLockService.isLockedByUser(seatId,showId,userId)) {
            return false;
        }
        return !bookingRepository.existsByBookedSeatsContainingAndShow(seat, show,"CONFIRMED");
    }






}
