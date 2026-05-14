package com.miageholding.gestionparc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Assurance {
    private int id;
    private String typeAssurance;
    private String assureur;
    private String numeroPolice;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private double montant;
    private int idVehicule;
    private byte[] documentScan;
    private LocalDate dateCreation;
    private Vehicule vehicule;

    public Assurance() {
        this.dateCreation = LocalDate.now();
    }

    public Assurance(String typeAssurance, String assureur, String numeroPolice, 
                 LocalDate dateDebut, LocalDate dateFin, double montant) {
        this();
        this.typeAssurance = typeAssurance;
        this.assureur = assureur;
        this.numeroPolice = numeroPolice;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.montant = montant;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTypeAssurance() { return typeAssurance; }
    public void setTypeAssurance(String typeAssurance) { this.typeAssurance = typeAssurance; }
    public String getAssureur() { return assureur; }
    public void setAssureur(String assureur) { this.assureur = assureur; }
    public String getNumeroPolice() { return numeroPolice; }
    public void setNumeroPolice(String numeroPolice) { this.numeroPolice = numeroPolice; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public int getIdVehicule() { return idVehicule; }
    public void setIdVehicule(int idVehicule) { this.idVehicule = idVehicule; }
    public byte[] getDocumentScan() { return documentScan; }
    public void setDocumentScan(byte[] documentScan) { this.documentScan = documentScan; }
    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    public boolean isExpiree() {
        return LocalDate.now().isAfter(dateFin);
    }

    public boolean expireDans(int jours) {
        return LocalDate.now().plusDays(jours).isAfter(dateFin);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Assurance assurance = (Assurance) o;
        return id == assurance.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Assurance{" +
                "id=" + id +
                ", typeAssurance='" + typeAssurance + '\'' +
                ", assureur='" + assureur + '\'' +
                ", numeroPolice='" + numeroPolice + '\'' +
                '}';
    }
}