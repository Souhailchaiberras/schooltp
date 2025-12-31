package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import com.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CoursService {

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private FiliereRepository filiereRepository;

    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    public Optional<Cours> getCoursById(Long id) {
        return coursRepository.findById(id);
    }

    public Cours saveCours(Cours cours) {
        return coursRepository.save(cours);
    }

    public void deleteCours(Long id) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));


        List<Eleve> elevesACopier = new ArrayList<>(cours.getEleves());
        List<Filiere> filieresACopier = new ArrayList<>(cours.getFilieres());


        for (Eleve eleve : elevesACopier) {
            eleve.getCours().remove(cours);
        }
        cours.getEleves().clear();


        for (Filiere filiere : filieresACopier) {
            filiere.getCours().remove(cours);
        }
        cours.getFilieres().clear();


        coursRepository.saveAndFlush(cours);


        coursRepository.delete(cours);
    }

    public Cours attacherFiliere(Long coursId, Long filiereId) {
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));

        if (!cours.getFilieres().contains(filiere)) {
            cours.getFilieres().add(filiere);
            filiere.getCours().add(cours);
            coursRepository.save(cours);
        }

        return cours;
    }

    public List<Cours> getCoursByFiliere(Long filiereId) {
        return coursRepository.findByFiliereId(filiereId);
    }
}