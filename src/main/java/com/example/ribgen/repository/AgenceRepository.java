package com.example.ribgen.repository;

import com.example.ribgen.model.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgenceRepository extends JpaRepository<Agence, String> {
    Agence findByCodeAgence(String codeAgence);
}
