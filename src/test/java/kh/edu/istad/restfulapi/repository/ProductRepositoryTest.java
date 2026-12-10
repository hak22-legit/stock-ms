package kh.edu.istad.restfulapi.repository;


import kh.edu.istad.restfulapi.model.Product;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Slf4j
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void testFindAvailableProducts(){
        List<Product> productList = repository.findAvailableProducts(true,10);
        productList.forEach(product -> {
            IO.println("Products found : " + product.getId() + " - " + product.getName());
        });
    }

}

