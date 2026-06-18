package com.pheladi.scamalertapi.controller;

import com.pheladi.scamalertapi.model.Scam;
import com.pheladi.scamalertapi.service.ScamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController

@CrossOrigin("*")

@RequestMapping("/api/scams")

public class ScamController {

    @Autowired

    private ScamService service;

    @PostMapping

    public Scam reportScam(
            @RequestBody Scam scam
    ){

        return service.saveScam(scam);
    }

    @GetMapping

    public List<Scam> getScams(){

        return service.getAllScams();
    }
}