package com.practice.orderservice.client;

import com.practice.orderservice.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

        @GetMapping("/api/product/getbyId/{id}")
        ProductResponse getProductById(@PathVariable Long id);

        @PutMapping("/api/product/reduceStock/{id}/{quantity}")
        ProductResponse reduceStock(@RequestParam int quantity, @PathVariable Long id);

        }
