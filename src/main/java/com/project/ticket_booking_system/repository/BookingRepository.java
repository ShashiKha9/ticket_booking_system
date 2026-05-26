package com.project.ticket_booking_system.repository;

import com.project.ticket_booking_system.model.Booking;
import com.project.ticket_booking_system.model.Seat;
import com.project.ticket_booking_system.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {

    boolean existsByBookedSeatsContainingAndShow(Seat seat, Show show,String status);
}
