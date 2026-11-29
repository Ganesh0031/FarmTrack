package com.example.framtrack.Dto;

public class FarmResponse {
    private Long id;
    private String name;
    private String surveyNumber;

    public FarmResponse() {
    }

    public FarmResponse(Long id, String name, String surveyNumber) {
        this.id = id;
        this.name = name;
        this.surveyNumber = surveyNumber;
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
}
