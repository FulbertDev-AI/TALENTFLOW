package com.talentflow.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "DEV_DEPT") // Fait le lien exact avec ta table Oracle
public class Department {

    @Id
    @Column(name = "DEPTNO")
    private Long deptno;

    @Column(name = "DNAME")
    private String dname;

    @Column(name = "LOC")
    private String loc;

    // Constructeurs
    public Department() {}

    public Department(Long deptno, String dname, String loc) {
        this.deptno = deptno;
        this.dname = dname;
        this.loc = loc;
    }

    // Getters et Setters (indispensables pour que Java lise et écrive les données)
    public Long getDeptno() { return deptno; }
    public void setDeptno(Long deptno) { this.deptno = deptno; }

    public String getDname() { return dname; }
    public void setDname(String dname) { this.dname = dname; }

    public String getLoc() { return loc; }
    public void setLoc(String loc) { this.loc = loc; }
}