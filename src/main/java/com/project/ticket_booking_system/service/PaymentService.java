package com.project.ticket_booking_system.service;

import com.project.ticket_booking_system.interfaces.PaymentStrategy;
import com.project.ticket_booking_system.model.Booking;
import com.project.ticket_booking_system.model.Seat;
import com.project.ticket_booking_system.model.Show;
import com.project.ticket_booking_system.repository.BookingRepository;
import com.project.ticket_booking_system.repository.SeatRepository;
import com.project.ticket_booking_system.repository.ShowRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PaymentService {

    private final BookingService bookingService;

    private final Map<String, PaymentStrategy> strategyMap;



    public PaymentService(BookingService bookingService,Map<String,PaymentStrategy> strategyMap) {
        this.bookingService=bookingService;
        this.strategyMap=strategyMap;

    }

    public void processPayment(Long bookingId,Long userId,String method,Double amount){

        PaymentStrategy strategy = strategyMap.get(method);

        if (strategy == null) {
            throw new RuntimeException("Invalid payment method");
        }

        if(strategy.processPayment(bookingId,amount)){
            bookingService.confirmBooking(bookingId,userId);

        }else{
            bookingService.cancelBooking(bookingId,userId);
        }
    }


}
