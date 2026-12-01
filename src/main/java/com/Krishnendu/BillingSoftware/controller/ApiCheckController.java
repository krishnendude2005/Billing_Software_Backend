package com.Krishnendu.BillingSoftware.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiCheckController {
    @GetMapping("/check")
    public String check() {
        return "OK";
    }
}
