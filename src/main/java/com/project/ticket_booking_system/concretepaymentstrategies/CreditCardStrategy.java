package com.project.ticket_booking_system.concretepaymentstrategies;

import com.project.ticket_booking_system.interfaces.PaymentStrategy;
import org.springframework.stereotype.Service;

@Service("CREDIT")
public class CreditCardStrategy implements PaymentStrategy {

    @Override
    public boolean processPayment(Long bookingId, Double amount) {
        return false;
    }
}
