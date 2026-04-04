package com.blooddonation.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Long id;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username must be 3-30 characters")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 4, message = "Password must be at least 4 characters")
    private String password;

    @NotBlank(message = "Full name is required")
    private String fullName;

    private String role; // ADMIN or DONOR

    private String bloodGroup;

    @Min(value = 18, message = "Donor must be at least 18 years old")
    private Integer age;

    private String phone;

    private String area;

    private LocalDate lastDonationDate;
}
