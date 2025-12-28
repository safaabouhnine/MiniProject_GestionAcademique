package com.example.school.repositories;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FiliereRepository extends JpaRepository<Filiere, Long> {

    List<Filiere> findFiliereById(Long id);
}
