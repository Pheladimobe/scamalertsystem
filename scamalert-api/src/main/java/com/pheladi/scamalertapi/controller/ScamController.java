package com.pheladi.scamalertapi.controller;

import com.pheladi.scamalertapi.dto.ScamRequest;
import com.pheladi.scamalertapi.dto.ScamResponse;
import com.pheladi.scamalertapi.service.ScamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/scams")
@CrossOrigin("*")
public class ScamController {

    private final ScamService service;

    public ScamController(ScamService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ScamResponse> report(@Valid @RequestBody ScamRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.report(request));
    }

    @GetMapping
    public List<ScamResponse> list() {
        return service.findAll();
    }
}