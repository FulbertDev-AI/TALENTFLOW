package com.talentflow.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "DEV_EMP")
public class Employee {

    @Id
    @Column(name = "EMPNO")
    private Long empno;

    @Column(name = "ENAME")
    private String ename;

    @Column(name = "JOB")
    private String job;

    @Column(name = "MGR")
    private Long mgr;

    @Column(name = "HIREDATE")
    private LocalDate hiredate;

    @Column(name = "SAL")
    private Double sal;

    @Column(name = "COMM")
    private Double comm;

    @Column(name = "DEPTNO")
    private Long deptno;

    // Constructeurs
    public Employee() {}

    // Getters et Setters
    public Long getEmpno() { return empno; }
    public void setEmpno(Long empno) { this.empno = empno; }

    public String getEname() { return ename; }
    public void setEname(String ename) { this.ename = ename; }

    public String getJob() { return job; }
    public void setJob(String job) { this.job = job; }

    public Long getMgr() { return mgr; }
    public void setMgr(Long mgr) { this.mgr = mgr; }

    public LocalDate getHiredate() { return hiredate; }
    public void setHiredate(LocalDate hiredate) { this.hiredate = hiredate; }

    public Double getSal() { return sal; }
    public void setSal(Double sal) { this.sal = sal; }

    public Double getComm() { return comm; }
    public void setComm(Double comm) { this.comm = comm; }

    public Long getDeptno() { return deptno; }
    public void setDeptno(Long deptno) { this.deptno = deptno; }
}