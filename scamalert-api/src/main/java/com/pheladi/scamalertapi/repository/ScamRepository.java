package com.pheladi.scamalertapi.repository;

import com.pheladi.scamalertapi.model.Scam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScamRepository extends JpaRepository<Scam, Long> {

    List<Scam> findAllByOrderByCreatedAtDesc();
}