package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class Farm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @NotNull
    private String name;
    private String surveyNumber;
    @ManyToOne
    @JsonBackReference
    private FarmerRegistration farmer;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "farm")
    List<CropSession>cropSessionsList;

    public Farm() {
    }

    public Farm(Long id, String name, String surveyNumber, FarmerRegistration farmerId, List<CropSession> cropSessionsList) {
        this.id = id;
        this.name = name;
        this.surveyNumber = surveyNumber;
        this.farmer = farmerId;
        this.cropSessionsList = cropSessionsList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurveyNumber() {
        return surveyNumber;
    }

    public void setSurveyNumber(String surveyNumber) {
        this.surveyNumber = surveyNumber;
    }

    public FarmerRegistration getFarmerId() {
        return farmer;
    }

    public void setFarmerId(FarmerRegistration farmerId) {
        this.farmer = farmerId;
    }

    public List<CropSession> getCropSessionsList() {
        return cropSessionsList;
    }

    public void setCropSessionsList(List<CropSession> cropSessionsList) {
        this.cropSessionsList = cropSessionsList;
    }
}
