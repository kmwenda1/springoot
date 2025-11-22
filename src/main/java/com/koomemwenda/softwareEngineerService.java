package com.koomemwenda;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class softwareEngineerService {
    private softwareEngineerRepository softwareEngineerRepository;

    public softwareEngineerService(
            softwareEngineerRepository softwareEngineerRepository
    ) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<softwareEngineer> getAllsoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public void insertsoftwareEngineer(
            softwareEngineer softwareEngineer) {
        softwareEngineerRepository.save(softwareEngineer);
    }

    public List<softwareEngineer> getsoftwareEngineersById(
            Integer id) {
        return Collections.singletonList(softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        "The softwareEngineer with id " + id + " does not exist")));


    }
}

