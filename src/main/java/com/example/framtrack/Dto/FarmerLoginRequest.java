package com.example.framtrack.Dto;

public class FarmerLoginRequest {
    private String mobileNumber;

    public FarmerLoginRequest() {
    }

    public FarmerLoginRequest(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
