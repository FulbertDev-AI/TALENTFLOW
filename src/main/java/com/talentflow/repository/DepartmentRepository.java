package com.talentflow.repository;

import com.talentflow.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    // Rien à écrire ici, JpaRepository fournit déjà toutes les méthodes CRUD de base !
}