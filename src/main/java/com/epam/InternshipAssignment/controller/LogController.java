package com.epam.InternshipAssignment.controller;


import com.epam.InternshipAssignment.dto.LogsDto;
import com.epam.InternshipAssignment.service.LogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class LogController {
    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping
    public LogsDto getLogs() {
        return logService.getLogs();
    }
}
