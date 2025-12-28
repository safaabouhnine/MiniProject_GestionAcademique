package com.example.school.services.ImplServices;

import com.example.school.entities.Cours;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;

import com.example.school.repositories.FiliereRepository;
import com.example.school.services.CoursService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImplCoursService implements CoursService {
    private final CoursRepository coursrepos;
    private final FiliereRepository filiererepo;

    public ImplCoursService(CoursRepository coursrepos, FiliereRepository filiererepo) {
        this.coursrepos = coursrepos;
        this.filiererepo = filiererepo;
    }
    @Override
    public Cours saveCours(Cours cours) {
        return coursrepos.save(cours);
    }

    @Override
    public Cours updateCours(Cours cours) {
        return coursrepos.save(cours);
    }

    @Override
    public void deleteCours(Long coursId) {
        coursrepos.deleteById(coursId);
    }

    @Override
    public Cours getCoursById(Long id){
        return coursrepos.findById(id).orElseThrow();
    }

    @Override
    public List<Cours> getAllCours() {
        return coursrepos.findAll();
    }


    @Override
    public void assignCoursToFiliere(Long cours_id, Long filiere_id) {
       Cours cours = coursrepos.findById(cours_id).orElseThrow();
       Filiere filiere = filiererepo.findById(filiere_id).orElseThrow();
       cours.setFiliere(filiere);
       coursrepos.save(cours);
    }
}
