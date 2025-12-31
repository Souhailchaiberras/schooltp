package com.example.school.controllers;

import com.example.school.entities.Cours;
import com.example.school.services.CoursService;
import com.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("cours", coursService.getAllCours());
        return "cours/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/form";
    }

    @PostMapping
    public String createCours(@ModelAttribute Cours cours, @RequestParam(required = false) Long filiereId) {
        Cours savedCours = coursService.saveCours(cours);
        if (filiereId != null) {
            coursService.attacherFiliere(savedCours.getId(), filiereId);
        }
        return "redirect:/cours";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Cours cours = coursService.getCoursById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/edit";
    }

    @PostMapping("/{id}")
    public String updateCours(@PathVariable Long id, @ModelAttribute Cours cours) {
        cours.setId(id);
        coursService.saveCours(cours);
        return "redirect:/cours";
    }

    @GetMapping("/{id}/delete")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }

    @PostMapping("/{coursId}/attach-filiere/{filiereId}")
    public String attachFiliere(@PathVariable Long coursId, @PathVariable Long filiereId) {
        coursService.attacherFiliere(coursId, filiereId);
        return "redirect:/cours";
    }
}