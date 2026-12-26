package com.bank.app;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.modelmapper.internal.bytebuddy.asm.Advice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    CustomerRepository customerRepository;

    public CustomerDTO createNewCustomer(@Valid CustomerDTO customerDTO) {
        Customer newCust = modelMapper.map(customerDTO,Customer.class);
        Customer createdCust = customerRepository.save(newCust);
        return modelMapper.map(createdCust,CustomerDTO.class);
    }

    public List<CustomerDTO> getAllCustomers() {
        List<Customer> allCustomers = customerRepository.findAll();
        List<CustomerDTO> allCustomersDTO = allCustomers.stream().
                map(cust -> modelMapper.map(cust,CustomerDTO.class)).
                collect(Collectors.toList());
        return allCustomersDTO;
    }

    public CustomerDTO getCustomerByID(Long id) {
       Customer existCust = customerRepository.findById(id).
                orElseThrow(() -> new RuntimeException("No customer found"));

       return modelMapper.map(existCust,CustomerDTO.class);
    }

    public CustomerDTO deleteCustomer(Long id) {
        Customer existCust = customerRepository.findById(id).
                orElseThrow(() -> new RuntimeException("No customer found"));
        customerRepository.delete(existCust);
        return modelMapper.map(existCust,CustomerDTO.class);
    }

    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {
        Customer existCust = customerRepository.findById(id).
                orElseThrow(() -> new RuntimeException("No customer found"));
        Customer upCust = modelMapper.map(customerDTO,Customer.class);
        existCust.setEmail(upCust.getEmail());
        existCust.setFirstName(upCust.getFirstName());
        existCust.setLastName(upCust.getLastName());
        existCust.setPhoneNumber(upCust.getPhoneNumber());
        customerRepository.save(existCust);
        return customerDTO;
    }
}
