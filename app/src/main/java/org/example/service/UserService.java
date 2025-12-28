package org.example.service;

import java.util.List;

import org.example.dto.UserRequestDto;
import org.example.dto.UserResponseDto;
import org.example.dto.UserUpdateDto;
import org.example.exception.EmailAlreadyExistsException;
import org.example.mapper.UserMapper;
import org.example.model.User;
import org.example.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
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


    public UserResponseDto getUser(@NotNull Long id){
        try {
            return userMapper.toDto(userRepository.getReferenceById(id));
        } catch (EntityNotFoundException e) {
            throw new EntityNotFoundException("User not found"+id);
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
    public UserResponseDto updateUser(@NotNull Long id, @NotNull UserUpdateDto entity){
        User user = userRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException(
            "User not found with id " + id));
        if (entity.getEmail() != null && userRepository.existsByEmail(entity.getEmail()) && user.getEmail()!=entity.getEmail()) {
        throw new EmailAlreadyExistsException("Email already in use");
    }
        
        userMapper.updateUserFromDto(entity, user);
        return userMapper.toDto(userRepository.save(user));
    }

    public UserResponseDto deleteUser(Long id) {
        User user = userRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException(
            "User not found with id " + id));
        userRepository.delete(user);
        return userMapper.toDto(user);
    }
    
}
