package com.talentflow.repository;

import com.talentflow.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Hérite automatiquement de findAll(), save(), deleteById(), etc.
}
