package com.example.ticketbooking.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String genre;

    
    @Column(nullable = false)
    private Integer duration;
    
    @Column(nullable = false)
    private double ticketPrice;
    
    private int totalSeats;

}
