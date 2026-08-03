package com.practice.orderservice.client;

import com.practice.orderservice.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

        @GetMapping("/api/product/getbyId/{id}")
        ProductResponse getProductById(@PathVariable Long id);

}
