package com.talentflow.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "DEV_STATISTIQUE")
public class Statistique {

    @Id // JPA demande obligatoirement un identifiant, on utilise le numéro du département
    @Column(name = "NUMDEPT")
    private Long numdept;

    @Column(name = "NBREEMP")
    private Integer nbreEmp;

    // Constructeurs
    public Statistique() {}

    // Getters et Setters
    public Long getNumdept() { return numdept; }
    public void setNumdept(Long numdept) { this.numdept = numdept; }

    public Integer getNbreEmp() { return nbreEmp; }
    public void setnbreEmp(Integer nbreEmp) { this.nbreEmp = nbreEmp; }
}