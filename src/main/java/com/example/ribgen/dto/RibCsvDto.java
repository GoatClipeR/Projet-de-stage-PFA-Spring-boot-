package com.example.ribgen.dto;

public class RibCsvDto {
    private String codeDevise;
    private String codeAgence;
    private String serieCompte;

    // Constructeurs
    public RibCsvDto() {}

    public RibCsvDto(String codeDevise, String codeAgence, String serieCompte) {
        this.codeDevise = codeDevise;
        this.codeAgence = codeAgence;
        this.serieCompte = serieCompte;
    }

    // Getters et Setters
    public String getCodeDevise() { return codeDevise; }
    public void setCodeDevise(String codeDevise) { this.codeDevise = codeDevise; }
    
    public String getCodeAgence() { return codeAgence; }
    public void setCodeAgence(String codeAgence) { this.codeAgence = codeAgence; }
    
    public String getSerieCompte() { return serieCompte; }
    public void setSerieCompte(String serieCompte) { this.serieCompte = serieCompte; }
}