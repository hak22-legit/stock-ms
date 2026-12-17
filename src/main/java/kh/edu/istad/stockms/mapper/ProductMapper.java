package kh.edu.istad.stockms.mapper;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.model.Product;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring" )
public interface ProductMapper {

    public ProductResponse toProductResponse(Product product);

}
