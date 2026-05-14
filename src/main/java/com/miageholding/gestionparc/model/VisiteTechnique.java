package com.miageholding.gestionparc.model;

import java.time.LocalDate;
import java.util.Objects;

public class VisiteTechnique {
    private int id;
    private LocalDate datePrevue;
    private LocalDate dateRealisee;
    private String resultat;
    private double montant;
    private String centreControle;
    private String observations;
    private int idVehicule;
    private byte[] certifieScan;
    private Vehicule vehicule;

    public enum Resultat {
        CONFORME, NON_CONFORME, DEFECTUEUX
    }

    public VisiteTechnique() {
        this.datePrevue = LocalDate.now();
    }

    public VisiteTechnique(LocalDate datePrevue, String centreControle) {
        this.datePrevue = datePrevue;
        this.centreControle = centreControle;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDate getDatePrevue() { return datePrevue; }
    public void setDatePrevue(LocalDate datePrevue) { this.datePrevue = datePrevue; }
    public LocalDate getDateRealisee() { return dateRealisee; }
    public void setDateRealisee(LocalDate dateRealisee) { this.dateRealisee = dateRealisee; }
    public String getResultat() { return resultat; }
    public void setResultat(String resultat) { this.resultat = resultat; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public String getCentreControle() { return centreControle; }
    public void setCentreControle(String centreControle) { this.centreControle = centreControle; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
    public int getIdVehicule() { return idVehicule; }
    public void setIdVehicule(int idVehicule) { this.idVehicule = idVehicule; }
    public byte[] getCertifieScan() { return certifieScan; }
    public void setCertifieScan(byte[] certifieScan) { this.certifieScan = certifieScan; }
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    public boolean isEnRetard() {
        return LocalDate.now().isAfter(datePrevue);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VisiteTechnique that = (VisiteTechnique) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "VisiteTechnique{" +
                "id=" + id +
                ", datePrevue=" + datePrevue +
                ", resultat='" + resultat + '\'' +
                '}';
    }
}