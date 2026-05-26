package com.project.ticket_booking_system.controller;

import com.project.ticket_booking_system.model.Seat;
import com.project.ticket_booking_system.request.PaymentRequest;
import com.project.ticket_booking_system.service.PaymentService;
import com.project.ticket_booking_system.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public String processPayment(@RequestBody PaymentRequest request) {
        paymentService.processPayment(request.getBookingId(), request.getUserId(), request.getMethod(), request.getAmount());
        return "Payment processed";
    }


}
