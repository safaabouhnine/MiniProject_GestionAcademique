package com.example.school.controllers;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.services.EleveService;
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
    @Autowired
    private EleveService eleveService;

    @GetMapping
    public String getFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getFilieres());
        return "/filieres/filieres-list";
    }

    @GetMapping("{id}")
    public String getFiliereDetails(@PathVariable long id, Model model) {
        model.addAttribute("filiere", filiereService.getFiliereById(id));
        model.addAttribute("eleves", filiereService.getElevesByFiliereId(id));
        model.addAttribute("cours", filiereService.getCoursByFiliereId(id));
        return "/filieres/filieres-details";
    }

    @GetMapping("/nouveau")
    public String showAddForm( Model model) {
        model.addAttribute("filiere", new Filiere());
        return "/filieres/filiere-formulaire";
    }

    @PostMapping("/save")
    public String saveEleve(@ModelAttribute("filiere")Filiere filiere) {
        filiereService.saveFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/modifier/{id}")
    public String showModifyForm(@PathVariable Long id, Model model) {
        model.addAttribute("filiere", filiereService.getFiliereById(id));
        model.addAttribute("eleves", filiereService.getElevesByFiliereId(id));
        model.addAttribute("cours", filiereService.getCoursByFiliereId(id));
        return "/filieres/filiere-formulaire";
    }

    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";}
    }
