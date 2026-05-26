package com.project.ticket_booking_system.request;
import lombok.Data;

@Data
public class PaymentRequest {
    private Long bookingId;
    private Long userId;
    private String method; // UPI, CARD
    private Double amount;
}
