package kh.edu.istad.stockms.mapper;


import kh.edu.istad.stockms.dto.CreateUserRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.model.User;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring" )

public interface UserMapper {


    UserResponse toUserResponse(User user);


    User fromCreateUserRequest(CreateUserRequest createUserRequest);

}
