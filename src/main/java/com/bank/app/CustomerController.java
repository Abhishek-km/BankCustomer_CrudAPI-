package com.bank.app;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/customers")
    public ResponseEntity<?> createCustomer( @Valid @RequestBody CustomerDTO customerDTO){

        CustomerDTO createdCustomer = customerService.createNewCustomer(customerDTO);
        return new ResponseEntity<>(createdCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/customers")
    public ResponseEntity<?> getCustomers(){
        List<CustomerDTO> customerDTOS = customerService.getAllCustomers();
        return new ResponseEntity<>(customerDTOS, HttpStatus.FOUND);
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<?> getCustomersById(@PathVariable Long id) {
        CustomerDTO customer = customerService.getCustomerByID(id);
        return new ResponseEntity<>(customer, HttpStatus.FOUND);
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        CustomerDTO deletedCustomer = customerService.deleteCustomer(id);
        return new ResponseEntity<>(deletedCustomer, HttpStatus.OK);
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<?> UpdateCustomer(@PathVariable Long id, @RequestBody CustomerDTO customerDTO) {
        CustomerDTO updatedCustomer = customerService.updateCustomer(id,customerDTO);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

}
