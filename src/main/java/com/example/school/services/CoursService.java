package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.repositories.CoursRepository;

import java.util.List;

public interface CoursService {

    Cours saveCours(Cours cours);
    Cours updateCours(Cours cours);
    void deleteCours(Long coursId);
    List<Cours> getAllCours();
    Cours getCoursById(Long id);

    void assignCoursToFiliere(Long cours_id, Long filiere_id);
}
