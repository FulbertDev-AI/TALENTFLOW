package com.talentflow.controller;

import com.talentflow.entity.Employee;
import com.talentflow.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 1. Liste complète des employés
    @GetMapping("/employees")
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employee-list";
    }

    // 2. Afficher le formulaire d'ajout d'un nouvel employé
    @GetMapping("/employees/new")
    public String showCreateForm(Model model) {
        // On passe un objet vide que le formulaire HTML va remplir
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    // 3. Traiter l'enregistrement du formulaire (Ajout ou Modification)
    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        // Sauvegarde directe en BDD (le salaire est accepté quel que soit le montant)
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // 4. Afficher le formulaire de modification pré-rempli
    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        employeeService.getEmployeeById(id).ifPresent(employee -> 
            model.addAttribute("employee", employee)
        );
        return "employee-form";
    }

    // 5. Supprimer un employé
    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }

    // 6. Page de simulation (Appel PL/SQL)
    @GetMapping("/simulation")
    public String showSimulationPage(Model model) {
        // Écran initial avant recherche
        return "simulation";
    }

    // 7. Traiter la simulation après soumission du matricule
    @PostMapping("/simulation/calculer")
    public String runSimulation(@RequestParam("empno") Long empno, Model model) {
        // Appel de la méthode de service qui exécute la procédure Oracle 'EMPLOYE_GRADE'
        Map<String, Object> resultatsOracle = employeeService.getEmployeeGradeAndRevenue(empno);
        
        // On renvoie les résultats calculés à la vue HTML
        model.addAttribute("empno", empno);
        model.addAttribute("grade", resultatsOracle.get("grade"));
        model.addAttribute("revenue", resultatsOracle.get("revenue"));
        model.addAttribute("error", resultatsOracle.get("error"));
        
        return "simulation";
    }
}