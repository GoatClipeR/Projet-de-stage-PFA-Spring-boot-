package com.example.ribgen.model;



import jakarta.persistence.*;

@Entity // Cette annotation indique que cette classe sera une table en base de données
public class Client {

    @Id // C’est la clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incrémentation de l'ID
    private Long id;

    private String nom;
    private String prenom;
    private String cin;            // Identifiant unique du client
    private String email;
    private String dateNaissance; // Pour simplifier on laisse String, on pourra utiliser LocalDate plus tard

    // Constructeur vide requis par JPA
    public Client() {}

    // Constructeur pratique si tu veux créer un client en code
    public Client(String nom, String prenom, String cin, String email, String dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.cin = cin;
        this.email = email;
        this.dateNaissance = dateNaissance;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }
}
