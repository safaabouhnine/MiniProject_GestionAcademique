package com.example.school.services.ImplServices;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import com.example.school.repositories.EleveRepository;
import com.example.school.repositories.FiliereRepository;
import com.example.school.services.FiliereService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplFiliereService implements FiliereService {

    private final FiliereRepository filiereRepo;

    public ImplFiliereService(FiliereRepository filiereRepo) {
        this.filiereRepo = filiereRepo;

    }

    @Override
    public Filiere getFiliereById(Long id) {
        return filiereRepo.findById(id).orElseThrow();
    }

    @Override
    public List<Filiere> getFilieres() {
        return filiereRepo.findAll();
    }

    @Override
    public Filiere saveFiliere(Filiere filiere) {
        return filiereRepo.save(filiere);
    }

    @Override
    public Filiere updateFiliere(Filiere filiere) {
        return filiereRepo.save(filiere);
    }

    @Override
    public void deleteFiliere(Long id) {
        filiereRepo.deleteById(id);
    }

    @Override
    public List<Eleve> getElevesByFiliereId(Long filiereId) {
        Filiere filiere= filiereRepo.findById(filiereId).orElseThrow();
        return filiere.getEleves();
    }

    @Override
    public List<Cours> getCoursByFiliereId(Long filiereId) {
        Filiere filiere= filiereRepo.findById(filiereId).orElseThrow();
        return filiere.getCours();
    }
}
