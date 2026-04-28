package com.epam.InternshipAssignment.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChaosController { // yes yes more warpstone for the chaos engines!

    @PostMapping("/chaos")
    public void chaos() {
        System.exit(0);
    }
}
