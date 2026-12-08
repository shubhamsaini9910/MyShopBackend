package com.shubham.myshop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gw/fwk")
public class Testing {

    @GetMapping("/")
    public ResponseEntity<String> getData() {
        return ResponseEntity.ok("Hello World");
    }
}