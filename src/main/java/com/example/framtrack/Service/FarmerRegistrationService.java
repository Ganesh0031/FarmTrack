package com.example.framtrack.Service;

import com.example.framtrack.Dto.FarmerLoginRequest;
import com.example.framtrack.Dto.FarmerLoginResponse;
import com.example.framtrack.Dto.FarmerRegistrationRequest;
import com.example.framtrack.Dto.FarmerRegistrationResponse;

public interface FarmerRegistrationService {
     FarmerRegistrationResponse registerFarmer(FarmerRegistrationRequest farmerRegistrationRequest);
     FarmerLoginResponse farmerLogin(FarmerLoginRequest farmerLoginRequest);

}
