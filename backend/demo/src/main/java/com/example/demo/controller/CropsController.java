package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CropsService;

@RestController 
@RequestMapping("/api/crops")
public class CropsController {
    @Autowired 
    private CropsService cropsService;
}
