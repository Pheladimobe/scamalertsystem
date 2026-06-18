package com.pheladi.scamalertapi.repository;

import com.pheladi.scamalertapi.model.Scam;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ScamRepository
        extends JpaRepository<Scam, Long> {
}