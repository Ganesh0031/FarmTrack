package com.example.framtrack.Dto;

import jakarta.validation.constraints.NotNull;

public class FarmerRegistrationResponse {

    private Long id;
    private String fullName;
    private String mobileNumber;

    public FarmerRegistrationResponse() {
    }

    public FarmerRegistrationResponse(Long id, String fullName, String mobileNumber) {
        this.id = id;
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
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
}
