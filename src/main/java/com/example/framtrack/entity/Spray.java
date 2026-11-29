package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Spray {
    @Id
    private Long Id;
    private String name;
    @ManyToOne
    @JsonBackReference
    private CropSession cropSession;
}
