package kh.edu.istad.restfulapi.controller;


import kh.edu.istad.restfulapi.dto.ProductResponse;
import kh.edu.istad.restfulapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/available")
    public ResponseEntity<List<ProductResponse>> finlAvailableProducts(
            @RequestParam(defaultValue = "true") Boolean isAvailable,
            @RequestParam(defaultValue = "0") Integer quantity
    ) {
        return ResponseEntity.ok(
                productService.findAvailableProducts(isAvailable, quantity)
        );

    }

}
