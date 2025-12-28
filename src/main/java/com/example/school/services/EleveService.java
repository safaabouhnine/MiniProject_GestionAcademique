package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;

import java.util.List;

public interface EleveService {
    Eleve getEleveById(Long id);
    List<Eleve> getAllEleves();
    Eleve addEleve(Eleve eleve);
    Eleve updateEleve(Eleve eleve);
    void deleteEleve(Long id);

    void affectToFiliere(Long EleveId, Long filiereId);

    void RegisterToCours(Long EleveId,List<Long> coursIds);

}
