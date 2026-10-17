package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.demo.entity.Crops;

public interface CropsRepository extends MongoRepository<Crops,String>{
    
}
