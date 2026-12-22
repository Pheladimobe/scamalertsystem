package com.pheladi.scamalertapi.service;

import com.pheladi.scamalertapi.dto.ScamRequest;
import com.pheladi.scamalertapi.dto.ScamResponse;
import com.pheladi.scamalertapi.model.Scam;
import com.pheladi.scamalertapi.repository.ScamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScamService {

    private final ScamRepository repository;

    public ScamService(ScamRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ScamResponse report(ScamRequest request) {
        Scam scam = new Scam(
                request.title().trim(),
                request.description().trim(),
                request.location().trim(),
                request.category().trim(),
                clean(request.phone()),
                clean(request.email())
        );
        return ScamResponse.from(repository.save(scam));
    }

    @Transactional(readOnly = true)
    public List<ScamResponse> findAll() {
        return repository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(ScamResponse::from)
                .toList();
    }

    private String clean(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }
}