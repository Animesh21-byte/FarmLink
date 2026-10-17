package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Crops")
public class Crops {
    @Id 
    private String id;
    private String name;
    private String quantity;
    private String price;
    private String location;
    private String sellerName;

}
    