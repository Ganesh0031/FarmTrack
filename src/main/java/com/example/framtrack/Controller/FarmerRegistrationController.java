package com.example.framtrack.Controller;

import com.example.framtrack.Dto.FarmerLoginRequest;
import com.example.framtrack.Dto.FarmerLoginResponse;
import com.example.framtrack.Dto.FarmerRegistrationRequest;
import com.example.framtrack.Dto.FarmerRegistrationResponse;
import com.example.framtrack.Service.FarmerRegistrationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/registration")
public class FarmerRegistrationController {
    private FarmerRegistrationService farmerRegistrationService;

    public FarmerRegistrationController(FarmerRegistrationService farmerRegistrationService) {
        this.farmerRegistrationService = farmerRegistrationService;
    }
    @PostMapping("/add")
    public ResponseEntity<FarmerRegistrationResponse> farmerRegistration(@RequestBody @Valid FarmerRegistrationRequest farmerRegistrationRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(farmerRegistrationService.registerFarmer(farmerRegistrationRequest));
    }
    @PostMapping("/login")
    public ResponseEntity<FarmerLoginResponse>farmerLogin(@RequestBody FarmerLoginRequest farmerLoginRequest){
        return ResponseEntity.status(HttpStatus.OK).body(farmerRegistrationService.farmerLogin(farmerLoginRequest));
    }


}
