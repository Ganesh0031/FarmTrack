package com.example.framtrack.Dto;

import java.util.List;

public class CropSessionResponse {
    private Long id;

    private String name;

    private Long farmId;

    private List<Long> farmExpenseIds;

    private List<Long> fertilizerIds;

    private List<Long> sprayIds;

    public CropSessionResponse() {
    }

    public CropSessionResponse(Long id, String name, Long farmId, List<Long> farmExpenseIds, List<Long> fertilizerIds, List<Long> sprayIds) {
        this.id = id;
        this.name = name;
        this.farmId = farmId;
        this.farmExpenseIds = farmExpenseIds;
        this.fertilizerIds = fertilizerIds;
        this.sprayIds = sprayIds;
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

    public Long getFarmId() {
        return farmId;
    }

    public void setFarmId(Long farmId) {
        this.farmId = farmId;
    }

    public List<Long> getFarmExpenseIds() {
        return farmExpenseIds;
    }

    public void setFarmExpenseIds(List<Long> farmExpenseIds) {
        this.farmExpenseIds = farmExpenseIds;
    }

    public List<Long> getFertilizerIds() {
        return fertilizerIds;
    }

    public void setFertilizerIds(List<Long> fertilizerIds) {
        this.fertilizerIds = fertilizerIds;
    }

    public List<Long> getSprayIds() {
        return sprayIds;
    }

    public void setSprayIds(List<Long> sprayIds) {
        this.sprayIds = sprayIds;
    }
}
