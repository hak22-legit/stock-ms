package kh.edu.istad.restfulapi.service;

import kh.edu.istad.restfulapi.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity);

}
