package com.miageholding.gestionparc.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Mission {
    private int id;
    private String libelle;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String destination;
    private double kilometragePrevu;
    private double kilometrageRealise;
    private String etat;
    private int idVehicule;
    private int idResponsable;
    private Vehicule vehicule;
    private Utilisateur responsable;

    public enum StatutMission {
        EN_COURS, TERMINEE, ANNULEE
    }

    public Mission() {
        this.dateDebut = LocalDate.now();
        this.etat = StatutMission.EN_COURS.name();
        this.kilometrageRealise = 0;
        this.kilometragePrevu = 0;
    }

    public Mission(String libelle, String description, String destination) {
        this();
        this.libelle = libelle;
        this.description = description;
        this.destination = destination;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public double getKilometragePrevu() { return kilometragePrevu; }
    public void setKilometragePrevu(double kilometragePrevu) { this.kilometragePrevu = kilometragePrevu; }
    public double getKilometrageRealise() { return kilometrageRealise; }
    public void setKilometrageRealise(double kilometrageRealise) { this.kilometrageRealise = kilometrageRealise; }
    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }
    public int getIdVehicule() { return idVehicule; }
    public void setIdVehicule(int idVehicule) { this.idVehicule = idVehicule; }
    public int getIdResponsable() { return idResponsable; }
    public void setIdResponsable(int idResponsable) { this.idResponsable = idResponsable; }
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    public Utilisateur getResponsable() { return responsable; }
    public void setResponsable(Utilisateur responsable) { this.responsable = responsable; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Mission mission = (Mission) o;
        return id == mission.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Mission{" +
                "id=" + id +
                ", libelle='" + libelle + '\'' +
                ", destination='" + destination + '\'' +
                ", etat='" + etat + '\'' +
                '}';
    }
}