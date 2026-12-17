package kh.edu.istad.stockms.controller;



<<<<<<< HEAD:src/main/java/kh/edu/istad/restfulapi/controller/UserController.java
import jakarta.persistence.PostUpdate;
import jakarta.validation.Valid;
import kh.edu.istad.restfulapi.dto.CreateUserRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.service.UserService;
=======
import jakarta.validation.Valid;
import kh.edu.istad.stockms.dto.CreateUserRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.dto.UserUpdateRequest;
import kh.edu.istad.stockms.service.UserService;
>>>>>>> 6c5068c0808f715ef93e6d1fc0d4bd4fc44a86aa:src/main/java/kh/edu/istad/stockms/controller/UserController.java
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @GetMapping("/paging")
    public Page<UserResponse> getAllWithPaging(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize

    ) {
        return userService.getAllWithPaging(pageNumber, pageSize);
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id) {
        return userService.getById(id);
    }

    @PostMapping
    public UserResponse createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        return userService.createUser(createUserRequest);
    }

    @DeleteMapping
    public void deleteById(
            @RequestParam UUID id
    ) {
        userService.deleteById(id);
    }

    @PutMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest request
            )
    {
        return userService.updateById(id, request);
    }

}
