package com.example.ribgen.repository;

import com.example.ribgen.model.Rib;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RibRepository extends JpaRepository<Rib, Long> {
}
