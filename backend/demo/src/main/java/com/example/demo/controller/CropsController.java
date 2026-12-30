package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.Crops;
import com.example.demo.service.CropsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
@RequestMapping("/api/crops")
@CrossOrigin(
    origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "https://farmlink-frontend-sigma.vercel.app/"
    },
    allowCredentials = "true"
)
public class CropsController {
    @Autowired 
    private CropsService cropsService;

    @PostMapping
    public ResponseEntity<?> postMethodName(@RequestBody Crops crops) {
        cropsService.saveCrops(crops);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Crops>> getMethodName() {
        return new ResponseEntity<>(cropsService.getAllCrops(),HttpStatus.OK);
    }   
}
