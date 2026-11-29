package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.time.LocalDate;

@Entity
public class Fertilizer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double expense;
    private  int quantity;

    private LocalDate localDate;
    @ManyToOne
    @JsonBackReference
    private CropSession cropSession;

}
