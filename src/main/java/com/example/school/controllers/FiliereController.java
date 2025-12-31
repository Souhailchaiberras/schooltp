package com.example.school.controllers;

import com.example.school.entities.Filiere;
import com.example.school.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "filieres/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @PostMapping
    public String createFiliere(@ModelAttribute Filiere filiere) {
        filiereService.saveFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.getFiliereById(id)
                .orElseThrow(() -> new RuntimeException("Filière non trouvée"));
        model.addAttribute("filiere", filiere);
        return "filieres/edit";
    }

    @PostMapping("/{id}")
    public String updateFiliere(@PathVariable Long id, @ModelAttribute Filiere filiere) {
        filiere.setId(id);
        filiereService.saveFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/{id}/delete")
    public String deleteFiliere(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }
}