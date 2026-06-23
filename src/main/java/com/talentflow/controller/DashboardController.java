package com.talentflow.controller;

import com.talentflow.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // Intercepte la racine de l'application (http://localhost:8080/)
    @GetMapping("/")
    public String redirectToDashboard() {
        return "redirect:/dashboard";
    }

    // Affiche la page du tableau de bord
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        // On récupère les statistiques calculées par ton trigger Oracle
        model.addAttribute("stats", dashboardService.getDepartmentStats());
        
        // Renvoie vers le fichier HTML 'src/main/resources/templates/dashboard.html'
        return "dashboard";
    }
}