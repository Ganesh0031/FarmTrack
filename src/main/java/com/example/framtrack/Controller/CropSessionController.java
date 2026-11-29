package com.example.framtrack.Controller;

import com.example.framtrack.Dto.CropSessionRequest;
import com.example.framtrack.Dto.CropSessionResponse;
import com.example.framtrack.Service.CropSessionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/crop")
public class CropSessionController {

    private final CropSessionService cropSessionService;

    public CropSessionController(CropSessionService cropSessionService) {
        this.cropSessionService = cropSessionService;
    }
    @PostMapping("/add")
    public ResponseEntity<CropSessionResponse> addCropSession(@RequestBody CropSessionRequest cropSessionRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(cropSessionService.addCropSession(cropSessionRequest));

    }
}
