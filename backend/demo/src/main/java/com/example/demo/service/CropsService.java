package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Crops;
import com.example.demo.repository.CropsRepository;

@Service 
public class CropsService{
    @Autowired 
    private CropsRepository cropsRepository;

    public void saveCrops(Crops crops){
        cropsRepository.save(crops);
    }

    public List<Crops> getAllCrops(){
        return cropsRepository.findAll();
    }
}
