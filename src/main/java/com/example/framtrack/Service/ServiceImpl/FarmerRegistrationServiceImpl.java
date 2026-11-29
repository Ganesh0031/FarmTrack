package com.example.framtrack.Service.ServiceImpl;

import com.example.framtrack.Dto.FarmerLoginRequest;
import com.example.framtrack.Dto.FarmerLoginResponse;
import com.example.framtrack.Dto.FarmerRegistrationRequest;
import com.example.framtrack.Dto.FarmerRegistrationResponse;
import com.example.framtrack.Service.FarmerRegistrationService;

import com.example.framtrack.config.ConfigClass;
import com.example.framtrack.entity.FarmerRegistration;
import com.example.framtrack.repository.FramerRegistrationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class FarmerRegistrationServiceImpl implements FarmerRegistrationService {
    private FramerRegistrationRepository framerRegistrationRepository;
    private ModelMapper modelMapper;

    public FarmerRegistrationServiceImpl(FramerRegistrationRepository framerRegistrationRepository, ModelMapper modelMapper) {
        this.framerRegistrationRepository = framerRegistrationRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public FarmerRegistrationResponse registerFarmer(FarmerRegistrationRequest farmerRegistrationRequest) {
        FarmerRegistration farmer= modelMapper.map(farmerRegistrationRequest,FarmerRegistration.class);
        framerRegistrationRepository.save(farmer);
        return modelMapper.map(farmer,FarmerRegistrationResponse.class);
    }

    @Override
    public FarmerLoginResponse farmerLogin(FarmerLoginRequest farmerLoginRequest){
       boolean mobileNumber=framerRegistrationRepository.existsByMobileNumber(farmerLoginRequest.getMobileNumber());
       if(!mobileNumber) throw new RuntimeException("Mobile Number Not exist");
       Long otp= Long.valueOf(ConfigClass.generateOtp());
        FarmerRegistration farmer=framerRegistrationRepository.findByMobileNumber(farmerLoginRequest.getMobileNumber())
               .orElseThrow(()->new RuntimeException("Farmer Not Found"));
       farmer.setOtp(otp);
       framerRegistrationRepository.save(farmer);
       FarmerLoginResponse farmerLoginResponse=new FarmerLoginResponse();
       farmerLoginResponse.setMessage("Otp Generate SuccessFully");
       farmerLoginResponse.setOtp(otp);
       return farmerLoginResponse;


    }
}
