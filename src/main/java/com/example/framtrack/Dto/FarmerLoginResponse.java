package com.example.framtrack.Dto;

public class FarmerLoginResponse {

    private String message;
    private Long otp;

    public FarmerLoginResponse() {
    }

    public FarmerLoginResponse(String message, Long otp) {

        this.message=message;
        this.otp=otp;
    }

    public Long getOtp() {
        return otp;
    }

    public void setOtp(Long otp) {
        this.otp = otp;
    }




    public void setMessage(String message){
        this.message=message;
    }
    public String getMessage(){
        return message;
    }
}
