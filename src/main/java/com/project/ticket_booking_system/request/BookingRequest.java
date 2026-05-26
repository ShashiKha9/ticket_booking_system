package com.project.ticket_booking_system.request;

import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {
    private List<Long> seatIds;
    private Long showId;
    private  Long userId;
}
