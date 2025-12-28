package com.example.school.services;

import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;

public interface DossierService {

    DossierAdministratif generateAuto(Eleve eleve);
}
