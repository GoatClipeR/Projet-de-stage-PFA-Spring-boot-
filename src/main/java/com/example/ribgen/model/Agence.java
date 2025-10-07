package com.example.ribgen.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
public class Agence {

    @Id
    private String codeAgence; 

    private String nomAgence;  
    private String codeVille;  

    public Agence() {}

    public Agence(String codeAgence, String nomAgence, String codeVille) {
        this.codeAgence = codeAgence;
        this.nomAgence = nomAgence;
        this.codeVille = codeVille;
    }

    public String getCodeAgence() {
        return codeAgence;
    }

    public void setCodeAgence(String codeAgence) {
        this.codeAgence = codeAgence;
    }

    public String getNomAgence() {
        return nomAgence;
    }

    public void setNomAgence(String nomAgence) {
        this.nomAgence = nomAgence;
    }

    public String getCodeVille() {
        return codeVille;
    }

    public void setCodeVille(String codeVille) {
        this.codeVille = codeVille;
    }
    
    @JsonProperty("code")
    public String getCode() {
        return codeAgence;
    }

    @JsonProperty("name")
    public String getName() {
        return nomAgence;
    }

    @JsonProperty("address")
    public String getAddress() {
        return codeVille; 
    }
}

