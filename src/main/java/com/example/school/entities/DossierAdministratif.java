package com.example.school.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "dossiers_administratifs")
public class DossierAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroInscription;

    @Column(nullable = false)
    private LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "eleve_id", nullable = false)
    private Eleve eleve;

    public DossierAdministratif() {
        this.dateCreation = LocalDate.now();
    }

    public DossierAdministratif(String numeroInscription, LocalDate dateCreation) {
        this.numeroInscription = numeroInscription;
        this.dateCreation = dateCreation;
    }

    // Méthode pour générer automatiquement le numéro d'inscription
    public void genererNumeroInscription(int sequenceNumber) {
        if (this.eleve != null && this.eleve.getFiliere() != null) {
            String filiereCode = this.eleve.getFiliere().getCode();
            int annee = LocalDate.now().getYear();
            int mois = LocalDate.now().getMonthValue();
            this.numeroInscription = String.format("%s-%d-%02d-%03d", filiereCode, annee, mois, sequenceNumber);
        }
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroInscription() {
        return numeroInscription;
    }

    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Eleve getEleve() {
        return eleve;
    }

    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
    }
}