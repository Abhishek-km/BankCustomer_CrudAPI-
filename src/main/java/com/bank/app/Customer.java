package com.bank.app;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import javax.xml.stream.XMLInputFactory;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
//@Table(name = "customers" ,
//        uniqueConstraints = @UniqueConstraint(columnNames = "email"))

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First Name cannot be blank ")
    @Size(min = 5, max = 50 , message = "First name should be between 5 to 50 character length")
    private String firstName;
    private String lastName;

    @Email
    @Column(unique = true)
    private  String email;
    private String phoneNumber;
}
