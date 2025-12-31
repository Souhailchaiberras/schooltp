package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Filiere;
import com.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FiliereService {

    @Autowired
    private FiliereRepository filiereRepository;

    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    public Optional<Filiere> getFiliereById(Long id) {
        return filiereRepository.findById(id);
    }

    public Filiere saveFiliere(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    public void deleteFiliere(Long id) {
        Filiere filiere = filiereRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));


        if (!filiere.getEleves().isEmpty()) {
            throw new RuntimeException("Impossible de supprimer une filière qui contient des élèves. Veuillez d'abord réaffecter ou supprimer les élèves.");
        }


        List<Cours> coursACopier = new ArrayList<>(filiere.getCours());


        for (Cours cours : coursACopier) {
            cours.getFilieres().remove(filiere);
        }
        filiere.getCours().clear();


        filiereRepository.saveAndFlush(filiere);


        filiereRepository.delete(filiere);
    }

    public Optional<Filiere> getFiliereByCode(String code) {
        return filiereRepository.findByCode(code);
    }
}