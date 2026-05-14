package com.miageholding.gestionparc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Affectation {
    private int id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String observations;
    private int idVehicule;
    private int idUtilisateur;
    private Vehicule vehicule;
    private Utilisateur utilisateur;

    public Affectation() {
        this.dateDebut = LocalDate.now();
    }

    public Affectation(int idVehicule, int idUtilisateur) {
        this();
        this.idVehicule = idVehicule;
        this.idUtilisateur = idUtilisateur;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
    public int getIdVehicule() { return idVehicule; }
    public void setIdVehicule(int idVehicule) { this.idVehicule = idVehicule; }
    public int getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(int idUtilisateur) { this.idUtilisateur = idUtilisateur; }
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Affectation that = (Affectation) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Affectation{" +
                "id=" + id +
                ", idVehicule=" + idVehicule +
                ", idUtilisateur=" + idUtilisateur +
                '}';
    }
}