package com.example.school.config;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.services.CoursService;
import com.example.school.services.EleveService;
import com.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private CoursService coursService;

    @Autowired
    private EleveService eleveService;

    @Override
    public void run(String... args) throws Exception {
        // Création des Filières
        Filiere info = new Filiere("INFO", "Informatique");
        Filiere math = new Filiere("MATH", "Mathématiques");
        Filiere phys = new Filiere("PHYS", "Physique");

        filiereService.saveFiliere(info);
        filiereService.saveFiliere(math);
        filiereService.saveFiliere(phys);

        // Création des Cours
        Cours algo = new Cours("ALGO101", "Algorithmes et Structures de Données");
        Cours bd = new Cours("BD101", "Bases de Données");
        Cours web = new Cours("WEB101", "Développement Web");
        Cours calcul = new Cours("CALC101", "Calcul Différentiel");
        Cours algebre = new Cours("ALG101", "Algèbre Linéaire");
        Cours mecanique = new Cours("MEC101", "Mécanique Classique");

        coursService.saveCours(algo);
        coursService.saveCours(bd);
        coursService.saveCours(web);
        coursService.saveCours(calcul);
        coursService.saveCours(algebre);
        coursService.saveCours(mecanique);

        // Rattacher les cours aux filières
        coursService.attacherFiliere(algo.getId(), info.getId());
        coursService.attacherFiliere(bd.getId(), info.getId());
        coursService.attacherFiliere(web.getId(), info.getId());

        coursService.attacherFiliere(calcul.getId(), math.getId());
        coursService.attacherFiliere(algebre.getId(), math.getId());
        coursService.attacherFiliere(algebre.getId(), info.getId()); // Cours partagé

        coursService.attacherFiliere(mecanique.getId(), phys.getId());
        coursService.attacherFiliere(calcul.getId(), phys.getId()); // Cours partagé

        // Création des Élèves
        Eleve eleve1 = new Eleve("Alami", "Ahmed");
        Eleve eleve2 = new Eleve("Bennani", "Fatima");
        Eleve eleve3 = new Eleve("Chakir", "Youssef");
        Eleve eleve4 = new Eleve("Daoudi", "Salma");
        Eleve eleve5 = new Eleve("El Amrani", "Karim");

        eleveService.createEleveWithDossier(eleve1, info.getId());
        eleveService.createEleveWithDossier(eleve2, info.getId());
        eleveService.createEleveWithDossier(eleve3, math.getId());
        eleveService.createEleveWithDossier(eleve4, phys.getId());
        eleveService.createEleveWithDossier(eleve5, info.getId());

        // Inscrire les élèves aux cours
        eleveService.inscriptionCours(eleve1.getId(), algo.getId());
        eleveService.inscriptionCours(eleve1.getId(), bd.getId());
        eleveService.inscriptionCours(eleve1.getId(), web.getId());

        eleveService.inscriptionCours(eleve2.getId(), algo.getId());
        eleveService.inscriptionCours(eleve2.getId(), algebre.getId());

        eleveService.inscriptionCours(eleve3.getId(), calcul.getId());
        eleveService.inscriptionCours(eleve3.getId(), algebre.getId());

        eleveService.inscriptionCours(eleve4.getId(), mecanique.getId());
        eleveService.inscriptionCours(eleve4.getId(), calcul.getId());

        eleveService.inscriptionCours(eleve5.getId(), web.getId());
        eleveService.inscriptionCours(eleve5.getId(), bd.getId());


    }
}