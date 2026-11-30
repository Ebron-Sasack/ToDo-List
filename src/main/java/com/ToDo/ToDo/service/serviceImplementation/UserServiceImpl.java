package com.ToDo.ToDo.service.serviceImplementation;

import com.ToDo.ToDo.dto.request.AddUserRequest;
import com.ToDo.ToDo.dto.request.DeleteUserRequest;
import com.ToDo.ToDo.dto.request.UpdateUserRequest;
import com.ToDo.ToDo.dto.response.UserResponse;
import com.ToDo.ToDo.entity.User;
import com.ToDo.ToDo.exception.AlreadyExistsException;
import com.ToDo.ToDo.exception.ResourceNotFound;
import com.ToDo.ToDo.repository.UserRepository;
import com.ToDo.ToDo.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;


    @Override
    public UserResponse addUser(AddUserRequest request) {

        if(userRepository.existsByEmail(request.email())){
            throw new AlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber());

        userRepository.save(user);

        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse updateUser(UpdateUserRequest request) {

        User user = userRepository.findByEmail(request.email()).orElseThrow(
                () -> new ResourceNotFound("Email not found")
        );

        user.setUsername(request.username());
        user.setPhoneNumber(request.phoneNumber());

        userRepository.save(user);
        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFound("User not found")
        );
        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public List<UserResponse> getUsers() {
        List<User> users = userRepository.findAll();
        return users.stream().map(this::convertToDto).toList();
    }

    @Override
    public void deleteUser(DeleteUserRequest request) {
        User user = userRepository.findByEmail(request.email()).orElseThrow(
                () -> new ResourceNotFound("User not found")
        );

        userRepository.delete(user);
    }


    private UserResponse convertToDto(User user) {
        return modelMapper.map(user, UserResponse.class);
    }
}
