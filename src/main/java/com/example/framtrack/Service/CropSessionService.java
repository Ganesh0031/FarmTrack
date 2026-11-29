package com.example.framtrack.Service;

import com.example.framtrack.Dto.CropSessionRequest;
import com.example.framtrack.Dto.CropSessionResponse;

public interface CropSessionService {
    CropSessionResponse addCropSession(CropSessionRequest cropSessionRequest);
}
