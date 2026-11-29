package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class FarmExpense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private  double expense;
    private LocalDate expenseDate;
    @ManyToOne
    @JsonBackReference
    private CropSession cropSession;
}
