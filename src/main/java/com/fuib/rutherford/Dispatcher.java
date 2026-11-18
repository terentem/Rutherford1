package com.fuib.rutherford;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Dispatcher {
    @GetMapping("/")
    public String hello() {
        return "Hi, from Rutherford Spring";
    }
}
