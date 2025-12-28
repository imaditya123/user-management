package org.example.service;

import java.util.List;
import java.util.Optional;

import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.example.dto.UserUpdateDto;
import org.example.exception.EmailAlreadyExistsException;
import org.example.exception.NotFoundException;
import org.example.mapper.UserMapper;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.constraints.NotNull;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository,UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }



    public List<UserResponseDto> getAllUser(){
        return userRepository.findAll().stream().map(user -> userMapper.toDto(user)).toList();
    }


    public UserResponseDto getUser(@NotNull String id){
        try {
            Optional<User> user = userRepository.getReferenceById(id);
            if(user.isEmpty())throw new NotFoundException("User not found"+id);
            return userMapper.toDto(user.get());
        } catch (NotFoundException e) {
            throw new NotFoundException("User not found"+id);
        }
    }

    public UserResponseDto createUser(@NotNull UserRequestDto user){
        String email = user.getEmail().trim().toLowerCase();
        user.setEmail(email);
        try {
            return userMapper.toDto(userRepository.save(userMapper.toEntity(user)));
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("User already exists with email: " + email);
        }
    }
    @Transactional
    public UserResponseDto updateUser(@NotNull String id, @NotNull UserUpdateDto entity){
        User user = userRepository.getReferenceById(id)
        .orElseThrow(() -> new NotFoundException(
            "User not found with id " + id));
        if (entity.getEmail() != null && userRepository.existsByEmail(entity.getEmail()) && user.getEmail()!=entity.getEmail()) {
        throw new EmailAlreadyExistsException("Email already in use");
    }
        
        userMapper.updateUserFromDto(entity, user);
        return userMapper.toDto(userRepository.save(user));
    }

    public UserResponseDto deleteUser(String id) {
        User user = userRepository.getReferenceById(id)
        .orElseThrow(() -> new NotFoundException(
            "User not found with id " + id));
        userRepository.delete(user);
        return userMapper.toDto(user);
    }
    
}
