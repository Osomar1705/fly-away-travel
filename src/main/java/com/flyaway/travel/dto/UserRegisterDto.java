package com.flyaway.travel.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegisterDto {
    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = ".*[A-Z].*", message = "Name must contain at least one uppercase letter")
    private String firstName;

    @NotBlank
    @Pattern(regexp = ".*[A-Z].*", message = "Lastname must contain at least one uppercase letter")
    private String lastName;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters long")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).+$", message = "Password must contain at least one letter and one number")
    private String password;
}
