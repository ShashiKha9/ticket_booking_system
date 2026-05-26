package com.project.ticket_booking_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long bookingId;
    @ManyToOne
    private  Show show;
    @ManyToMany
    private  List<Seat> bookedSeats;

    private String status;

//    public Booking(int bookingId, Show show, List<Seat> bookedSeats) {
//        this.bookingId = bookingId;
//        this.show = show;
//        this.bookedSeats = bookedSeats;
//    }
//
//    public int getBookingId() {
//        return bookingId;
//    }
//
//    public Show getShow() {
//        return show;
//    }
//
//    public List<Seat> getBookedSeats() {
//        return bookedSeats;
//    }
}
