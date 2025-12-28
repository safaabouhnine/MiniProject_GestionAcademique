package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;

import java.util.List;

public interface FiliereService {
    Filiere getFiliereById(Long id);
    List<Filiere> getFilieres();
    Filiere saveFiliere(Filiere filiere);
    Filiere updateFiliere(Filiere filiere);
    void deleteFiliere(Long id);
    List<Eleve> getElevesByFiliereId(Long filiereId);
    List<Cours> getCoursByFiliereId(Long filiereId);

}
