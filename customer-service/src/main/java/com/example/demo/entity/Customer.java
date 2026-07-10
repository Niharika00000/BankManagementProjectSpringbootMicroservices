package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank(message = "Name is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters and spaces, no numbers or special characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid and contain @")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "PAN or Aadhar number is required")
    @Column(unique = true)
    private String identityNumber;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must not be less than 18")
    @Max(value = 60, message = "Age must not be more than 60")
    private Integer age;

    // Stored as a BCrypt hash. Not required at the entity level (kept nullable) so that
    // customers created through the admin "new customer" form, which does not collect a
    // password, are unaffected. Only the signup flow enforces that a password is present.
    @Size(min = 6, message = "Password must be at least 6 characters")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

}