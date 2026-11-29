package com.example.framtrack.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CropSessionRequest {
    @NotBlank(message = "Crop session name is required")
    private String name;

    @NotNull(message = "Farm ID is required")
    private Long farmId;

    public CropSessionRequest() {
    }

    public CropSessionRequest(String name, Long farmId) {
        this.name = name;
        this.farmId = farmId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getFarmId() {
        return farmId;
    }

    public void setFarmId(Long farmId) {
        this.farmId = farmId;
    }
}
