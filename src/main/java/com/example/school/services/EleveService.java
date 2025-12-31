package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import com.example.school.repositories.DossierAdministratifRepository;
import com.example.school.repositories.EleveRepository;
import com.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EleveService {

    @Autowired
    private EleveRepository eleveRepository;

    @Autowired
    private FiliereRepository filiereRepository;

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private DossierAdministratifRepository dossierRepository;

    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }

    public Optional<Eleve> getEleveById(Long id) {
        return eleveRepository.findById(id);
    }

    public Eleve saveEleve(Eleve eleve) {
        return eleveRepository.save(eleve);
    }

    public Eleve createEleveWithDossier(Eleve eleve, Long filiereId) {
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));

        eleve.setFiliere(filiere);
        Eleve savedEleve = eleveRepository.save(eleve);


        int sequenceNumber = (int) (dossierRepository.count() + 1);
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setEleve(savedEleve);
        dossier.setDateCreation(LocalDate.now());
        dossier.genererNumeroInscription(sequenceNumber);
        dossierRepository.save(dossier);

        savedEleve.setDossierAdministratif(dossier);
        return savedEleve;
    }

    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }

    public Eleve inscriptionCours(Long eleveId, Long coursId) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));

        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        if (!eleve.getCours().contains(cours)) {
            eleve.getCours().add(cours);
            cours.getEleves().add(eleve);
            eleveRepository.save(eleve);
        }

        return eleve;
    }

    public Eleve affecterFiliere(Long eleveId, Long filiereId) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));

        eleve.setFiliere(filiere);
        return eleveRepository.save(eleve);
    }

    public List<Eleve> searchEleves(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return eleveRepository.findAll();
        }
        return eleveRepository.searchByNomOrPrenom(keyword);
    }
}