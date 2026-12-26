package com.bank.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {

    @GetMapping("/hello")
    public ResponseEntity<String> helloEndPoint(){
        return new ResponseEntity<>("Welcome to Hello Banking API" , HttpStatus.OK);
    }

    @PostMapping("/hello")
    public ResponseEntity<String> helloPostEndPoint(@RequestBody String name){
        return new ResponseEntity<>("Hello, " + name +" ! Welcome to Hello Banking API." , HttpStatus.OK);
    }
}
