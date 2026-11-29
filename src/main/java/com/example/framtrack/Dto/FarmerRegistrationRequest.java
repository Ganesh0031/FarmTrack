package com.example.framtrack.Dto;

import jakarta.validation.constraints.NotNull;

public class FarmerRegistrationRequest {
    @NotNull(message = "Full Name is required")
    private String fullName;
    @NotNull(message = "mobile number is required")
    private String mobileNumber;
    public FarmerRegistrationRequest() {
    }
    public FarmerRegistrationRequest(String fullName, String mobileNumber) {
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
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
