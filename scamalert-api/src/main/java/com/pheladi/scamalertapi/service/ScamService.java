package com.pheladi.scamalertapi.service;

import com.pheladi.scamalertapi.model.Scam;

import com.pheladi.scamalertapi.repository.ScamRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ScamService {

    @Autowired

    private ScamRepository repository;

    public Scam saveScam(Scam scam){

        return repository.save(scam);
    }

    public List<Scam> getAllScams(){

        return repository.findAll();
    }
}