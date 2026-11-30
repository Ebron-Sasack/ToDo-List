package com.ToDo.ToDo.controller;

import com.ToDo.ToDo.dto.request.AddUserRequest;
import com.ToDo.ToDo.dto.request.DeleteUserRequest;
import com.ToDo.ToDo.dto.request.UpdateUserRequest;
import com.ToDo.ToDo.dto.response.UserResponse;
import com.ToDo.ToDo.entity.User;
import com.ToDo.ToDo.payload.ApiResponse;
import com.ToDo.ToDo.repository.UserRepository;
import com.ToDo.ToDo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<UserResponse>> addUser(@RequestBody AddUserRequest request){

        UserResponse response = userService.addUser(request);

        return ResponseEntity.ok(new ApiResponse<>("User added successfully", response));
    }

    @PutMapping("/updateUser")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@RequestBody UpdateUserRequest request){

        UserResponse response = userService.updateUser(request);

        return ResponseEntity.ok(new ApiResponse<>("User updated successfully", response));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUser(){
        List<UserResponse> userResponseList = userService.getUsers();

        return ResponseEntity.ok(new ApiResponse<>("sucess",userResponseList));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<UserResponse>> deleteUser(@RequestBody DeleteUserRequest request){
        userService.deleteUser(request);
        return ResponseEntity.ok(new ApiResponse<>("User Deleted Sucessfully",null));
    }
}
