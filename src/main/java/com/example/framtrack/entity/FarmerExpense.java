package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
@Entity
public class FarmerExpense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String expense;
    private String note;
    private Double amount;
    private LocalDate date;
    @ManyToOne
    @JsonBackReference
    private FarmerRegistration farmer;

}
