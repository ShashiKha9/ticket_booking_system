package com.project.ticket_booking_system.interfaces;

public interface PaymentStrategy {
    boolean processPayment(Long bookingId, Double amount);
}
