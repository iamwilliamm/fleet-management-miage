package com.miageholding.gestionparc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Vehicule {
    private int id;
    private String marque;
    private String modele;
    private String immatriculation;
    private String numeroSerie;
    private LocalDate dateAchat;
    private LocalDate dateMiseService;
    private String etat;
    private double kilometrage;
    private String typeCarburant;
    private LocalDate dateDerniereRevision;
    private String couleur;
    private double prixAchat;
    private byte[] photo;
    private String observations;

    public enum Statut {
        DISPONIBLE, EN_MISSION, EN_PANNE, HORS_SERVICE, EN_REPARATION
    }

    public Vehicule() {
        this.etat = Statut.DISPONIBLE.name();
        this.dateMiseService = LocalDate.now();
        this.kilometrage = 0;
    }

    public Vehicule(String marque, String modele, String immatriculation, String numeroSerie) {
        this();
        this.marque = marque;
        this.modele = modele;
        this.immatriculation = immatriculation;
        this.numeroSerie = numeroSerie;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }
    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
    public LocalDate getDateAchat() { return dateAchat; }
    public void setDateAchat(LocalDate dateAchat) { this.dateAchat = dateAchat; }
    public LocalDate getDateMiseService() { return dateMiseService; }
    public void setDateMiseService(LocalDate dateMiseService) { this.dateMiseService = dateMiseService; }
    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }
    public double getKilometrage() { return kilometrage; }
    public void setKilometrage(double kilometrage) { this.kilometrage = kilometrage; }
    public String getTypeCarburant() { return typeCarburant; }
    public void setTypeCarburant(String typeCarburant) { this.typeCarburant = typeCarburant; }
    public LocalDate getDateDerniereRevision() { return dateDerniereRevision; }
    public void setDateDerniereRevision(LocalDate dateDerniereRevision) { this.dateDerniereRevision = dateDerniereRevision; }
    public String getCouleur() { return couleur; }
    public void setCouleur(String couleur) { this.couleur = couleur; }
    public double getPrixAchat() { return prixAchat; }
    public void setPrixAchat(double prixAchat) { this.prixAchat = prixAchat; }
    public byte[] getPhoto() { return photo; }
    public void setPhoto(byte[] photo) { this.photo = photo; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public String getDescription() {
        return marque + " " + modele + " (" + immatriculation + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicule = (Vehicule) o;
        return id == vehicule.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Vehicule{" +
                "id=" + id +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", immatriculation='" + immatriculation + '\'' +
                ", etat='" + etat + '\'' +
                '}';
    }
}