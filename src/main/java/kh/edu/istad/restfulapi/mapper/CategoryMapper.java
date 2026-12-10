package kh.edu.istad.restfulapi.mapper;


import kh.edu.istad.restfulapi.dto.CategoryResponse;
import kh.edu.istad.restfulapi.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring" )
public interface CategoryMapper {

    CategoryResponse toCategoryResponse(Category category);

}

