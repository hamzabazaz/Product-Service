package com.techie.microservice.product_service.dto;


import java.math.BigDecimal;

public record ProductRequest(String name, String description,String skuCode, BigDecimal price) {

}
