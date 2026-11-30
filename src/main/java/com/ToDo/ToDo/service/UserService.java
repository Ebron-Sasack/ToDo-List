package com.ToDo.ToDo.service;

import com.ToDo.ToDo.dto.request.AddUserRequest;
import com.ToDo.ToDo.dto.request.DeleteUserRequest;
import com.ToDo.ToDo.dto.request.UpdateUserRequest;
import com.ToDo.ToDo.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse addUser(AddUserRequest request);
    UserResponse updateUser(UpdateUserRequest request);
    UserResponse getUserById(Long id);
    List<UserResponse> getUsers();
    void deleteUser(DeleteUserRequest request);
}
