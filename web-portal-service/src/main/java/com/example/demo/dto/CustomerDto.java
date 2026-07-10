package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

    private Long customerId;

    @NotBlank(message = "Name is required")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters and spaces")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "PAN or Aadhar number is required")
    private String identityNumber;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must not be less than 18")
    @Max(value = 60, message = "Age must not be more than 60")
    private Integer age;

    // Intentionally has no @NotBlank/@Size validation here: this DTO is shared with the
    // existing admin "add/edit customer" form, which does not collect a password. Only the
    // dedicated SignupRequest enforces password rules; this field just carries it to
    // customer-service when set from the signup flow. WRITE_ONLY keeps it out of responses.
    private String password;

}
