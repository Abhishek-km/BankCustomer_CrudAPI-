package com.bank.app;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {
    private Long id;
    @NotBlank
    @Size(min = 6, max = 50 , message = "Fist name should be between 6 to 50 characters")
    private String firstName;
    private String lastName;
    @Email
    private  String email;
    private String phoneNumber;
}
