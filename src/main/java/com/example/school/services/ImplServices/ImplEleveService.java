package com.example.school.services.ImplServices;

import com.example.school.entities.Cours;
import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import com.example.school.repositories.EleveRepository;
import com.example.school.repositories.FiliereRepository;
import com.example.school.services.DossierService;
import com.example.school.services.EleveService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ImplEleveService implements EleveService {

    private final EleveRepository eleveRepo;
    private final FiliereRepository filiereRepo;
    private final CoursRepository coursRepo;
    private final DossierService dossierService;

    public ImplEleveService(EleveRepository eleveRepo, FiliereRepository filiereRepo, CoursRepository coursRepo, DossierService dossierService) {
        this.eleveRepo = eleveRepo;
        this.filiereRepo = filiereRepo;
        this.coursRepo = coursRepo;
        this.dossierService = dossierService;
    }

    @Override
    public Eleve getEleveById(Long id) {
        return eleveRepo.findById(id).orElseThrow();
    }

    @Override
    public List<Eleve> getAllEleves() {
        return eleveRepo.findAll();
    }

    @Override
    public Eleve addEleve(Eleve eleve) {
        Eleve savedEleve= eleveRepo.save(eleve);
        DossierAdministratif dossier = dossierService.generateAuto(savedEleve);
        savedEleve.setDossier(dossier);
        return eleveRepo.save(savedEleve);
    }

    @Override
    public Eleve updateEleve(Eleve eleve) {
        return eleveRepo.save(eleve);
    }

    @Override
    public void deleteEleve(Long id) {
        eleveRepo.deleteById(id);
    }

    @Override
    public void affectToFiliere(Long EleveId, Long filiereId) {
        Eleve eleve = eleveRepo.findById(EleveId).orElseThrow();
        Filiere filiere =filiereRepo.findById(filiereId).orElseThrow();
        eleve.setFiliere(filiere);
        eleveRepo.save(eleve);
    }

    @Override
    public void RegisterToCours(Long EleveId, List<Long> coursIds) {
        Eleve eleve = eleveRepo.findById(EleveId).orElseThrow();
        List<Cours> CoursAjout = coursRepo.findAllById(coursIds);
        eleve.setCours(CoursAjout);
        eleveRepo.save(eleve);
    }
}
