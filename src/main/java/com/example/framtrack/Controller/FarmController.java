package com.example.framtrack.Controller;

import com.example.framtrack.Dto.FarmRequest;
import com.example.framtrack.Dto.FarmResponse;
import com.example.framtrack.Dto.UpdateFarmRequest;
import com.example.framtrack.Service.FarmService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/farm")
@RestController
public class FarmController {
    private final  FarmService farmService;


    public FarmController(FarmService farmService) {
        this.farmService = farmService;
    }
    @PostMapping("/{farmerId}/add")
    public ResponseEntity<FarmResponse>addFarm(@RequestBody@Valid FarmRequest farmRequest, @PathVariable("farmerId") Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(farmService.addFarm(farmRequest,id));
    }
    @GetMapping("/getAllFarm")
    public ResponseEntity<List<FarmResponse>>getAllFarm(){
        return ResponseEntity.status(HttpStatus.OK).body(farmService.getAllFarm());
    }
    @PutMapping("/{farmId}/updateFarm")
    public ResponseEntity<FarmResponse>updateFarm(@PathVariable("farmId")Long FarmId,@RequestBody @Valid UpdateFarmRequest farmRequest){
        return ResponseEntity.status(HttpStatus.OK).body(farmService.updateFarm(FarmId,farmRequest));
    }
    @GetMapping("/{farmId}/getById")
     public ResponseEntity<FarmResponse>getById(@PathVariable("farmId")Long farmId){
        return ResponseEntity.status(HttpStatus.OK).body(farmService.getFarmById(farmId));
    }
    @DeleteMapping("/{farmId}")
    public ResponseEntity<Void>deleteById(@PathVariable("farmId")Long farmId){
          farmService.deleteFarm(farmId);
          return ResponseEntity.noContent().build();

    }

}
