package com.hackerrank.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // TODO: Should be Integer (tests expect Integer, not Long)
    private String flight;
    private String origin;
    private String destination;
    @ElementCollection
    private List<Integer> speedSeries;
}