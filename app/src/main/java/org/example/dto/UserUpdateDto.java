package org.example.dto;


import lombok.Data;
import jakarta.validation.constraints.Email;

@Data
public class UserUpdateDto {
    
    private String name;

    @Email(message = "Email should be valid")
    private String email;
    
    private String password;
}
