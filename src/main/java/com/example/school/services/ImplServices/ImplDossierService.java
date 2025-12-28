package com.example.school.services.ImplServices;

import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import com.example.school.repositories.DossierRepository;
import com.example.school.services.DossierService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ImplDossierService implements DossierService {

    private final DossierRepository dossierRepo;

    public ImplDossierService(DossierRepository dossierRepo) {
        this.dossierRepo = dossierRepo;
    }
    @Override
    public DossierAdministratif generateAuto(Eleve eleve) {
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setDateCreation(LocalDate.now());
        String codeFil = (eleve.getFiliere()!=null)?eleve.getFiliere().getCode():"EXT";
        String numero = codeFil+"-"+ LocalDate.now().getYear()+"-"+ eleve.getId();
        dossier.setNumeroInscription(numero);

        return dossierRepo.save(dossier);
    }
}
