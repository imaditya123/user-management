package org.example.controller;

import java.util.List;

import org.example.dto.ApiResponse;
import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.example.dto.UserUpdateDto;
import org.example.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.constraints.NotNull;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/user")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ApiResponse<List<UserResponseDto>> getUsers() {
        return ApiResponse.success(userService.getAllUser(), "Users are fetched Successfully!");
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponseDto> getUser(@PathVariable @NotNull String id) {
        return ApiResponse.success(userService.getUser(id), "User are fetched Successfully!");
    }

    @PostMapping
    public ApiResponse<UserResponseDto> createUser(@RequestBody UserRequestDto user) {
        return ApiResponse.success(userService.createUser(user), "User are created Successfully!",201);
    }

    @PatchMapping("/{id}")
    public ApiResponse<UserResponseDto> updateUser(@PathVariable @NotNull String id,@RequestBody UserUpdateDto user) {
        return ApiResponse.success(userService.updateUser(id,user), "User are updated Successfully!");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<UserResponseDto> deleteUser(@PathVariable @NotNull String id) {
        return ApiResponse.success(userService.deleteUser(id), "User is deleted Successfully!");
    }
    
}
