package org.example.model;


import lombok.Data;

import org.springframework.stereotype.Indexed;

import jakarta.validation.constraints.Email;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@Document(collection = "users")
public class User {

    @Id
    private String id;
    private String name;

    @Email
    private String email;

    private String password;
    
}
