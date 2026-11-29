package com.example.framtrack.Dto;

import jakarta.validation.constraints.NotNull;

public class UpdateFarmRequest {

    private String name;

    private String surveyNumber;

    public UpdateFarmRequest() {
    }

    public UpdateFarmRequest(String name, String surveyNumber) {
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
