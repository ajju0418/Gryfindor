package com.example.ticketbooking.service;

import com.example.ticketbooking.model.Movie;
import com.example.ticketbooking.repository.BookingRepository;
import com.example.ticketbooking.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;
    
    @Autowired
    private BookingRepository bookingRepository;

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }
    
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }

    public Map<String, Object> getMovieAvailability(Long movieId) {
        Movie movie = getMovieById(movieId);
        int bookedSeats = bookingRepository.findByMovieId(movieId).size();
        int remainingSeats = movie.getTotalSeats() - bookedSeats;
        
        Map<String, Object> response = new HashMap<>();
        response.put("movieTitle", movie.getTitle());
        response.put("totalSeats", movie.getTotalSeats());
        response.put("bookedSeats", bookedSeats);
        response.put("remainingSeats", remainingSeats);
        
        return response;
    }
}
