package com.example.framtrack.Dto;

import jakarta.validation.constraints.NotNull;

public class FarmRequest {
    @NotNull(message = "farm name is required!!")
    private String name;
    @NotNull(message = "Survey Number is required")
    private String surveyNumber;


    public FarmRequest() {
    }

    public FarmRequest(String name, String surveyNumber) {
        this.name = name;
        this.surveyNumber = surveyNumber;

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


}
