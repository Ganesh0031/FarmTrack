package com.example.framtrack.Service;

import com.example.framtrack.Dto.FarmRequest;
import com.example.framtrack.Dto.FarmResponse;
import com.example.framtrack.Dto.UpdateFarmRequest;
import com.example.framtrack.repository.FarmRepository;

import java.util.List;

public interface FarmService {
    FarmResponse addFarm (FarmRequest farmRequest,Long farmerId);
    List<FarmResponse>getAllFarm();
    FarmResponse getFarmById(Long id);
    FarmResponse updateFarm(Long id, UpdateFarmRequest farmRequest);
    void deleteFarm(Long id);

}
