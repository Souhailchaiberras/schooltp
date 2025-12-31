package com.example.school.controllers;

import com.example.school.entities.Eleve;
import com.example.school.services.CoursService;
import com.example.school.services.EleveService;
import com.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private EleveService eleveService;

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private CoursService coursService;

    @GetMapping
    public String listEleves(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("eleves", eleveService.searchEleves(keyword));
        } else {
            model.addAttribute("eleves", eleveService.getAllEleves());
        }
        model.addAttribute("keyword", keyword);
        return "eleves/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    @PostMapping
    public String createEleve(@ModelAttribute Eleve eleve, @RequestParam Long filiereId) {
        eleveService.createEleveWithDossier(eleve, filiereId);
        return "redirect:/eleves";
    }

    @GetMapping("/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));
        model.addAttribute("eleve", eleve);
        return "eleves/details";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/edit";
    }

    @PostMapping("/{id}")
    public String updateEleve(@PathVariable Long id, @ModelAttribute Eleve eleve, @RequestParam Long filiereId) {
        Eleve existingEleve = eleveService.getEleveById(id)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));

        existingEleve.setNom(eleve.getNom());
        existingEleve.setPrenom(eleve.getPrenom());
        eleveService.affecterFiliere(id, filiereId);

        return "redirect:/eleves/" + id;
    }

    @GetMapping("/{id}/delete")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @GetMapping("/{id}/inscrire-cours")
    public String showInscriptionForm(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));
        model.addAttribute("eleve", eleve);
        model.addAttribute("cours", coursService.getCoursByFiliere(eleve.getFiliere().getId()));
        return "eleves/inscrire-cours";
    }

    @PostMapping("/{eleveId}/inscrire-cours/{coursId}")
    public String inscrireCours(@PathVariable Long eleveId, @PathVariable Long coursId) {
        eleveService.inscriptionCours(eleveId, coursId);
        return "redirect:/eleves/" + eleveId;
    }
}