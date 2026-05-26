package com.project.ticket_booking_system.concretepaymentstrategies;

import com.project.ticket_booking_system.interfaces.PaymentStrategy;
import org.springframework.stereotype.Service;

@Service("UPI")
public class UpiStrategy implements PaymentStrategy {
    @Override
    public boolean processPayment(Long bookingId, Double amount) {
        return true;
    }
}
