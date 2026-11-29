package com.example.framtrack.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class FarmerRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    @Column(nullable = false)
    private String fullName;
    @Column(nullable = false,unique = true)
    private String mobileNumber;
    private Long otp;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "farmer")
    @JsonManagedReference
    List<Farm> farmList;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "farmer")
    @JsonManagedReference
 List<FarmerExpense>farmerExpensesList;
    public FarmerRegistration() {
    }

    public FarmerRegistration(Long id, String fullName, String mobileNumber, Long otp, List<Farm> farmList, List<FarmerExpense> farmerExpensesList) {
        this.id = id;
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
        this.otp = otp;
        this.farmList = farmList;
        this.farmerExpensesList = farmerExpensesList;
    }

    public List<Farm> getFarmList() {
        return farmList;
    }

    public void setFarmList(List<Farm> farmList) {
        this.farmList = farmList;
    }

    public List<FarmerExpense> getFarmerExpensesList() {
        return farmerExpensesList;
    }

    public void setFarmerExpensesList(List<FarmerExpense> farmerExpensesList) {
        this.farmerExpensesList = farmerExpensesList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Long getOtp() {
        return otp;
    }

    public void setOtp(Long otp) {
        this.otp = otp;
    }
}
