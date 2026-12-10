package kh.edu.istad.restfulapi.service.impl;

import kh.edu.istad.restfulapi.dto.ProductResponse;
import kh.edu.istad.restfulapi.mapper.ProductMapper;
import kh.edu.istad.restfulapi.model.Product;
import kh.edu.istad.restfulapi.repository.ProductRepository;
import kh.edu.istad.restfulapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity) {

        List<Product> products = productRepository.findAvailableProducts(isAvailable, quantity);

        return products.stream().map(productMapper::toProductResponse).toList();

    }





}
