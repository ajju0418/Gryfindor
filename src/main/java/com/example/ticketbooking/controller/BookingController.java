package com.example.ticketbooking.controller;

import com.example.ticketbooking.model.Booking;
import com.example.ticketbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    public Booking bookTicket(@RequestParam Long userId, @RequestParam Long movieId, @RequestParam String seatNumber) {
        return bookingService.bookTicket(userId, movieId, seatNumber);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getUserBookings(@PathVariable Long userId) {
        return bookingService.getBookingsByUser(userId);
    }
    
    @GetMapping("/movie/{movieId}")
    public List<Booking> getMovieBookings(@PathVariable Long movieId) {
        return bookingService.getBookingsByMovie(movieId);
    }

    @DeleteMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return "Booking cancelled successfully";
    }
}
