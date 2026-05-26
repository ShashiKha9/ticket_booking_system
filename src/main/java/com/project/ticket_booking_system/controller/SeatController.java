package com.project.ticket_booking_system.controller;

import com.project.ticket_booking_system.model.Seat;
import com.project.ticket_booking_system.model.Show;
import com.project.ticket_booking_system.service.SeatService;
import com.project.ticket_booking_system.service.ShowService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }



   @GetMapping("/show/{showId}")
    public List<Seat> fetchSeatsByShow(@PathVariable Long showId){
        return seatService.getSeatsByShow(showId);
   }

   @GetMapping("/show/{showId}/available-seats/{userId}")
   public List<Seat> fetchAvailableSeats(@PathVariable Long showId , @PathVariable Long userId){
      return  seatService.getAvailableSeats(showId,userId);
   }

}
