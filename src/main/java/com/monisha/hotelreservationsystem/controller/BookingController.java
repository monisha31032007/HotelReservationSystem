package com.monisha.hotelreservationsystem.controller;

import com.monisha.hotelreservationsystem.model.Booking;
import com.monisha.hotelreservationsystem.service.BookingService;
import com.monisha.hotelreservationsystem.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/booking")
    public String bookingForm(Model model) {
        model.addAttribute("booking", new Booking());
        return "booking";
    }

    @PostMapping("/booking")
    public String saveBooking(@ModelAttribute Booking booking) {
        bookingService.saveBooking(booking);
        return "redirect:/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }

    @GetMapping("/bookings")
    public String viewBookings(Model model) {

        model.addAttribute("bookings", bookingRepository.findAll());

        return "bookings";

    }
}