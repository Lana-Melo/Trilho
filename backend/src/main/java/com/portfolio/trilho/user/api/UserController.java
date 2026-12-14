package com.portfolio.trilho.user.api;

import com.portfolio.trilho.user.application.UserService;
import com.portfolio.trilho.user.application.dto.UserDTO;
import com.portfolio.trilho.user.api.dto.UserCreate;
import com.portfolio.trilho.user.api.dto.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    private UserResponse toUserResponse(UserDTO dto){
        return new UserResponse(
                dto.name(),
                dto.email(),
                dto.createdAt(),
                dto.createdBy(),
                dto.updateAt(),
                dto.updatedAt()
        );
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserCreate request){
        UserResponse response = toUserResponse(userService.createUser(request));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
