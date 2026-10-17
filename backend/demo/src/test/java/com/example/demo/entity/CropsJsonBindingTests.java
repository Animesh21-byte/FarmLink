package com.example.demo.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class CropsJsonBindingTests {
    @Test
    void bindsCropPostPayloadFields() throws Exception {
        String json = """
                {
                  "name": "Wheat",
                  "quantity": 500,
                  "price": 32,
                  "location": "Pune",
                  "sellerId": "seller-123"
                }
                """;

        Crops crops = new ObjectMapper().readValue(json, Crops.class);

        assertEquals("Wheat", crops.getName());
        assertEquals("500", crops.getQuantity());
        assertEquals("32", crops.getPrice());
        assertEquals("Pune", crops.getLocation());
        assertEquals("seller-123", crops.getSellerId());
    }
}
