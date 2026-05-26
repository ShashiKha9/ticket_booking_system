package com.project.ticket_booking_system.service;
import com.project.ticket_booking_system.model.Show;
import com.project.ticket_booking_system.repository.BookingRepository;
import com.project.ticket_booking_system.repository.SeatRepository;
import com.project.ticket_booking_system.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {



    private ShowRepository showRepository;

    public ShowService(SeatRepository seatRepository, BookingRepository bookingRepository, ShowRepository showRepository) {
        this.showRepository=showRepository;
    }


    public List<Show> getAllShows(){
      return  showRepository.findAll();
    }

}
