package com.project.ticket_booking_system.controller;

import com.project.ticket_booking_system.model.Show;
import com.project.ticket_booking_system.request.BookingRequest;
import com.project.ticket_booking_system.service.BookingService;
import com.project.ticket_booking_system.service.ShowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }



    @GetMapping
    public List<Show> fetchAllShows() {
        return showService.getAllShows();
    }
}
