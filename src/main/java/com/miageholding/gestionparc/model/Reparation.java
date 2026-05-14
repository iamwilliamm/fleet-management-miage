package com.miageholding.gestionparc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Reparation {
    private int id;
    private String typeReparation;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private double montant;
    private String atelier;
    private String etat;
    private int idVehicule;
    private Vehicule vehicule;

    public enum TypeReparation {
        ENTRETIEN, REPARATION_MECANIQUE, REPARATION_CARROSSERIE, VIDANGE, REMPLACEMENT_PNEU, AUTRE
    }

    public enum StatutReparation {
        EN_COURS, TERMINEE, EN_ATTENTE
    }

    public Reparation() {
        this.dateDebut = LocalDate.now();
        this.etat = StatutReparation.EN_ATTENTE.name();
    }

    public Reparation(String typeReparation, String description) {
        this();
        this.typeReparation = typeReparation;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTypeReparation() { return typeReparation; }
    public void setTypeReparation(String typeReparation) { this.typeReparation = typeReparation; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public String getAtelier() { return atelier; }
    public void setAtelier(String atelier) { this.atelier = atelier; }
    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }
    public int getIdVehicule() { return idVehicule; }
    public void setIdVehicule(int idVehicule) { this.idVehicule = idVehicule; }
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reparation reparation = (Reparation) o;
        return id == reparation.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Reparation{" +
                "id=" + id +
                ", typeReparation='" + typeReparation + '\'' +
                ", description='" + description + '\'' +
                ", etat='" + etat + '\'' +
                '}';
    }
}