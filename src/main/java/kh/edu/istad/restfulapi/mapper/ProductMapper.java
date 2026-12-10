package kh.edu.istad.restfulapi.mapper;

import kh.edu.istad.restfulapi.dto.ProductResponse;
import kh.edu.istad.restfulapi.model.Product;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring" )
public interface ProductMapper {

    public ProductResponse toProductResponse(Product product);

}
