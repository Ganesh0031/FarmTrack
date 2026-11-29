package com.example.framtrack.Service.ServiceImpl;

import com.example.framtrack.Dto.CropSessionRequest;
import com.example.framtrack.Dto.CropSessionResponse;
import com.example.framtrack.Service.CropSessionService;
import com.example.framtrack.entity.CropSession;
import com.example.framtrack.entity.Farm;
import com.example.framtrack.repository.CropSessionRepository;
import com.example.framtrack.repository.FarmRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class CropSessionImpl implements CropSessionService {
    private final CropSessionRepository cropSessionRepository;
    private final ModelMapper modelMapper;
    private final FarmRepository farmRepository;

    public CropSessionImpl(CropSessionRepository cropSessionRepository, ModelMapper modelMapper, FarmRepository farmRepository) {
        this.cropSessionRepository = cropSessionRepository;
        this.modelMapper = modelMapper;
        this.farmRepository = farmRepository;
    }

    @Override
    public CropSessionResponse addCropSession(CropSessionRequest cropSessionRequest) {
        CropSession cropSession=modelMapper.map(cropSessionRequest,CropSession.class);
        Farm farm = farmRepository.findById(cropSessionRequest.getFarmId())
                .orElseThrow(() -> new RuntimeException("Farm not found"));

        return modelMapper.map(cropSession,CropSessionResponse.class);
    }
}
