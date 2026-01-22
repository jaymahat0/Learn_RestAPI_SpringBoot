package com.mahato.learningSpringBoot.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddStudentRequestDto {
    @NotBlank(message = "Name is required.")
    @Size(min = 3, max = 30, message = "Name should be of length 3 to 30 characters.")
    private String name;

    @NotBlank(message = "email is required.")
    @Email(message = "Enter a valid email address.")
    private String email;
}
