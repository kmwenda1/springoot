package com.koomemwenda;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers")
public class softwareEngineerController {

    private final softwareEngineerService softwareEngineerService;

    public softwareEngineerController(softwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<softwareEngineer> getEngineers() {
    return softwareEngineerService.getAllsoftwareEngineers();
    }

    @GetMapping("{id}")
    public softwareEngineer getEngineerById(
            @PathVariable Integer id
    ) {
        return (softwareEngineer) softwareEngineerService.getsoftwareEngineersById(id);
    }


@PostMapping
    public void addNewsoftwareEngineer(
            @RequestBody softwareEngineer softwareEngineer) {
        softwareEngineerService.insertsoftwareEngineer(softwareEngineer);
    }
}

