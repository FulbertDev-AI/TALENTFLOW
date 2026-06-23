package com.talentflow.service;

import com.talentflow.entity.Employee;
import com.talentflow.repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // L'EntityManager permet de manipuler directement les objets de la BDD et d'appeler du PL/SQL
    @PersistenceContext
    private EntityManager entityManager;

    // 1. Récupérer tous les employés
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 2. Trouver un employé par son identifiant
    public Optional<Employee> getEmployeeById(Long empno) {
        return employeeRepository.findById(empno);
    }

    // 3. Sauvegarder ou modifier un employé (Accepte tous les montants de salaire)
    @Transactional
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // 4. Supprimer un employé
    @Transactional
    public void deleteEmployee(Long empno) {
        employeeRepository.deleteById(empno);
    }

    // 5. Appeler la procédure stockée Oracle 'EMPLOYE_GRADE'
    @Transactional
    public Map<String, Object> getEmployeeGradeAndRevenue(Long empno) {
        Map<String, Object> resultat = new HashMap<>();
        try {
            // Configuration de l'appel à la procédure stockée
            StoredProcedureQuery query = entityManager.createStoredProcedureQuery("EMPLOYE_GRADE");
            
            // Déclaration des paramètres IN et OUT comme dans ton script Oracle
            query.registerStoredProcedureParameter("p_empno", Long.class, ParameterMode.IN);
            query.registerStoredProcedureParameter("p_grade", Long.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter("p_revenue", Double.class, ParameterMode.OUT);

            // Passage de la valeur en entrée
            query.setParameter("p_empno", empno);

            // Exécution sur le serveur Oracle
            query.execute();

            // Récupération des valeurs calculées par Oracle
            Long grade = (Long) query.getOutputParameterValue("p_grade");
            Double revenue = (Double) query.getOutputParameterValue("p_revenue");

            resultat.put("grade", grade);
            resultat.put("revenue", revenue);
            
        } catch (Exception e) {
            // En cas d'employé introuvable ou d'erreur technique
            resultat.put("grade", null);
            resultat.put("revenue", null);
            resultat.put("error", "Une erreur est survenue ou l'employé n'existe pas.");
        }
        return resultat;
    }
}