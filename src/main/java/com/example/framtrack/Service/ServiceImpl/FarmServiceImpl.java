package com.example.framtrack.Service.ServiceImpl;

import com.example.framtrack.Dto.FarmRequest;
import com.example.framtrack.Dto.FarmResponse;
import com.example.framtrack.Dto.UpdateFarmRequest;
import com.example.framtrack.Service.FarmService;
import com.example.framtrack.entity.Farm;
import com.example.framtrack.entity.FarmerRegistration;
import com.example.framtrack.exception.ResourceNotFoundException;
import com.example.framtrack.repository.FarmRepository;
import com.example.framtrack.repository.FramerRegistrationRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FarmServiceImpl implements FarmService {


    private final FarmRepository farmRepository;
    private final FramerRegistrationRepository farmerRegister;
    private final ModelMapper modelMapper;

    public FarmServiceImpl(FarmRepository farmRepository, FramerRegistrationRepository farmerRegister, ModelMapper modelMapper) {
        this.farmRepository = farmRepository;
        this.farmerRegister = farmerRegister;
        this.modelMapper = modelMapper;
    }

    @Override
    public FarmResponse addFarm(FarmRequest farmRequest,Long farmerId) {
        FarmerRegistration farmerRegistration=farmerRegister.findById(farmerId).orElseThrow(()->new ResourceNotFoundException("Farmer is Not found with id :"+ farmerId));
       Farm farm=modelMapper.map(farmRequest,Farm.class);
       farm.setFarmerId(farmerRegistration);
       farmRepository.save(farm);
       return modelMapper.map(farm,FarmResponse.class);


    }

    @Override
    public List<FarmResponse> getAllFarm() {
        List<Farm>farms=farmRepository.findAll();
        return farms.stream()
                .map(farm -> modelMapper.map(farm, FarmResponse.class))
                .toList();
    }

    @Override

    public FarmResponse getFarmById(Long id) {
        Farm farm=farmRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Farm is not found with this id:" +id));
        return  modelMapper.map(farm,FarmResponse.class);
    }
    @Override
    public FarmResponse updateFarm(Long id, UpdateFarmRequest farmRequest) {
       Farm farm=farmRepository.findById(id)
               .orElseThrow(()->new ResourceNotFoundException("Farm is not found with id: "+id));
       if(farmRequest.getName()!=null)farm.setName(farmRequest.getName());
       if(farmRequest.getSurveyNumber()!=null)farm.setSurveyNumber(farmRequest.getSurveyNumber());
       Farm updateFarm=farmRepository.save(farm);
       return modelMapper.map(updateFarm,FarmResponse.class);
    }

    @Override
    public void deleteFarm(Long id) {
        boolean farm=farmRepository.existsById(id);
         if(!farm) throw  new ResourceNotFoundException("Farm not found with id: "+id);
         else{
             farmRepository.deleteById(id);
         }
    }
    }
