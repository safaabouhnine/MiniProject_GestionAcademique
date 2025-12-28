package com.example.school.repositories;

import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DossierRepository extends JpaRepository<DossierAdministratif, Long> {

}
