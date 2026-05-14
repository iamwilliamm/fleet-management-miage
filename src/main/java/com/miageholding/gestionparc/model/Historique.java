package com.miageholding.gestionparc.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Historique {
    private int id;
    private String operation;
    private String tableModifiee;
    private int idEntite;
    private String oldValue;
    private String newValue;
    private LocalDateTime dateOperation;
    private int idUtilisateur;
    private Utilisateur utilisateur;

    public Historique() {
        this.dateOperation = LocalDateTime.now();
    }

    public Historique(String operation, String tableModifiee, int idEntite) {
        this();
        this.operation = operation;
        this.tableModifiee = tableModifiee;
        this.idEntite = idEntite;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
    public String getTableModifiee() { return tableModifiee; }
    public void setTableModifiee(String tableModifiee) { this.tableModifiee = tableModifiee; }
    public int getIdEntite() { return idEntite; }
    public void setIdEntite(int idEntite) { this.idEntite = idEntite; }
    public String getOldValue() { return oldValue; }
    public void setOldValue(String oldValue) { this.oldValue = oldValue; }
    public String getNewValue() { return newValue; }
    public void setNewValue(String newValue) { this.newValue = newValue; }
    public LocalDateTime getDateOperation() { return dateOperation; }
    public void setDateOperation(LocalDateTime dateOperation) { this.dateOperation = dateOperation; }
    public int getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(int idUtilisateur) { this.idUtilisateur = idUtilisateur; }
    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Historique historique = (Historique) o;
        return id == historique.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Historique{" +
                "id=" + id +
                ", operation='" + operation + '\'' +
                ", tableModifiee='" + tableModifiee + '\'' +
                ", dateOperation=" + dateOperation +
                '}';
    }
}