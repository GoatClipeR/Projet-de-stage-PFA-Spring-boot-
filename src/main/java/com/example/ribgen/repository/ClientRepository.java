package com.example.ribgen.repository;

import com.example.ribgen.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    // Tu peux ajouter des méthodes personnalisées ici plus tard si besoin
}
