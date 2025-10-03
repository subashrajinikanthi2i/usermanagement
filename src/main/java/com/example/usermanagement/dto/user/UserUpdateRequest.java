package com.example.usermanagement.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateRequest {
    @Size(min = 3, max = 100)
    private String username;

    @Email
    @Size(max = 150)
    private String email;

    @Size(min = 6, max = 100)
    private String password;
}


