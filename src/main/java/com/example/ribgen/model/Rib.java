package com.example.ribgen.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.example.ribgen.service.RibService;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
public class Rib {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Champs saisis
    private String codeDevise;   // Exemple : "00", "12"
    private String codeAgence;   // Exemple : "1234"
    private String serieCompte;  // Exemple : "987654321"

    // Champs calculés
    private String lettreCle;    // Exemple : "4", "A", etc.
    private String cleRib;       // Exemple : "67"
    private String ribFinal;     // Exemple : "00778000C56789012367"

    @Column(name = "date_generation")
    private LocalDateTime dateGeneration;
    
    // Code banque (fixe pour Attijariwafa Bank)
    private String codeBanque = "007";  // Code banque d'Attijariwafa Bank

    // Constructeur vide (obligatoire pour JPA)
    public Rib() {
    	this.dateGeneration = LocalDateTime.now();
        this.codeBanque = "007";
    	
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeDevise() {
        return codeDevise;
    }

    public void setCodeDevise(String codeDevise) {
        this.codeDevise = codeDevise;
    }

    public String getCodeAgence() {
        return codeAgence;
    }

    public void setCodeAgence(String codeAgence) {
        this.codeAgence = codeAgence;
    }

    public String getSerieCompte() {
        return serieCompte;
    }

    public void setSerieCompte(String serieCompte) {
        this.serieCompte = serieCompte;
    }

    public String getLettreCle() {
        return lettreCle;
    }

    public void setLettreCle(String lettreCle) {
        this.lettreCle = lettreCle;
    }

    public String getCleRib() {
        return cleRib;
    }

    public void setCleRib(String cleRib) {
        this.cleRib = cleRib;
    }

    public String getRibFinal() {
        return ribFinal;
    }

    public void setRibFinal(String ribFinal) {
        this.ribFinal = ribFinal;
    }
    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }
    
    public String getCodeBanque() {
        return codeBanque;
    }

    public void setCodeBanque(String codeBanque) {
        this.codeBanque = codeBanque;
    }

    // Getters mappés pour le frontend
    @JsonProperty("ribComplet")
    public String getRibComplet() {
        return ribFinal;
    }
    
    // Méthode pour mettre à jour automatiquement la date
    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        if (this.dateGeneration == null) {
            this.dateGeneration = LocalDateTime.now();
        }
        if (this.codeBanque == null) {
            this.codeBanque = "007";
        }
    }
    public void genererRibDepuisService(RibService ribService) {
        // On appelle à nouveau le calcul complet avec les données existantes
        Rib ribCalcule = ribService.genererRib(this.codeDevise, this.codeAgence, this.serieCompte);

        // On récupère les champs calculés
        this.lettreCle = ribCalcule.getLettreCle();
        this.cleRib = ribCalcule.getCleRib();
        this.ribFinal = ribCalcule.getRibFinal();
        this.dateGeneration = ribCalcule.getDateGeneration();
    }

}
