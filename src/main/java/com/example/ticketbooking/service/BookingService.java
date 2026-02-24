package com.example.ticketbooking.service;

import com.example.ticketbooking.model.Booking;
import com.example.ticketbooking.model.Movie;
import com.example.ticketbooking.model.User;
import com.example.ticketbooking.repository.BookingRepository;
import com.example.ticketbooking.repository.MovieRepository;
import com.example.ticketbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private UserRepository userRepository;

    public Booking bookTicket(Long userId, Long movieId, String seatNumber) {
        // 1. Check if seat is already booked for this movie
        if (bookingRepository.existsByMovieIdAndSeatNumber(movieId, seatNumber)) {
            throw new RuntimeException("Seat " + seatNumber + " is already booked for this movie!");
        }

        // 2. Fetch User and Movie
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        // 3. Create Booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setMovie(movie);
        booking.setSeatNumber(seatNumber);
        booking.setBookingTime(LocalDateTime.now());
        booking.setAmountPaid(movie.getTicketPrice());

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public List<Booking> getBookingsByMovie(Long movieId) {
        return bookingRepository.findByMovieId(movieId);
    }

    public void cancelBooking(Long bookingId) {
        bookingRepository.deleteById(bookingId);
    }
}
