package com.example.ribgen.controller;

import com.example.ribgen.model.Agence;
import com.example.ribgen.repository.AgenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agences")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
public class AgenceController {

    @Autowired
    private AgenceRepository agenceRepository;

    // POST /agences → pour insérer une nouvelle agence
    @PostMapping
    public Agence createAgence(@RequestBody Agence agence) {
        return agenceRepository.save(agence);
    }

    // GET /agences → pour voir toutes les agences existantes
    @GetMapping
    public List<Agence> getAll() {
        return agenceRepository.findAll();
    }
}
