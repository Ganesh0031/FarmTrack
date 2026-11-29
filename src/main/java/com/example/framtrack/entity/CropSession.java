package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class CropSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    private String name;
    @ManyToOne
    @JsonBackReference
    private Farm farm;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "cropSession")
    List<FarmExpense> farmExpenseList;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "cropSession")
    List<Fertilizer>fertilizerList;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "cropSession")
    List<Spray>sprayList;

    public CropSession() {
    }

    public CropSession(Long id, String name, Farm farm, List<FarmExpense> farmExpenseList, List<Fertilizer> fertilizerList, List<Spray> sprayList) {
        this.id = id;
        this.name = name;
        this.farm = farm;
        this.farmExpenseList = farmExpenseList;
        this.fertilizerList = fertilizerList;
        this.sprayList = sprayList;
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

    public Farm getFarm() {
        return farm;
    }

    public void setFarm(Farm farm) {
        this.farm = farm;
    }

    public List<FarmExpense> getFarmExpenseList() {
        return farmExpenseList;
    }

    public void setFarmExpenseList(List<FarmExpense> farmExpenseList) {
        this.farmExpenseList = farmExpenseList;
    }

    public List<Fertilizer> getFertilizerList() {
        return fertilizerList;
    }

    public void setFertilizerList(List<Fertilizer> fertilizerList) {
        this.fertilizerList = fertilizerList;
    }

    public List<Spray> getSprayList() {
        return sprayList;
    }

    public void setSprayList(List<Spray> sprayList) {
        this.sprayList = sprayList;
    }
}
