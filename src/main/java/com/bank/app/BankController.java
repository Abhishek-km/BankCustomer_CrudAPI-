package com.bank.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("hello")
public class BankController {

    @GetMapping
    public ResponseEntity<String> helloEndPoint(){
        return new ResponseEntity<>("Welcome to Hello Banking API" , HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> helloPostEndPoint(@RequestBody String name){
        return new ResponseEntity<>("Hello, " + name +" ! Welcome to Hello Banking API." , HttpStatus.OK);
    }
}
