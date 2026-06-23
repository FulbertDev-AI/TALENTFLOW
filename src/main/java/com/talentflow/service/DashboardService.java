package com.talentflow.service;

import com.talentflow.entity.Statistique;
import com.talentflow.repository.StatistiqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private StatistiqueRepository statistiqueRepository;

    // Récupère les lignes de statistiques pour les afficher sous forme de graphiques ou tableaux
    public List<Statistique> getDepartmentStats() {
        return statistiqueRepository.findAll();
    }
}