package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.entity.Crops;
import com.example.demo.repository.CropsRepository;

public class CropsService{
    @Autowired 
    private CropsRepository cropsRepository;

    public void saveCrops(Crops crops){
        cropsRepository.save(crops);
    }
}
