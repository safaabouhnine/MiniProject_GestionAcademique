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
    public String ListEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "/eleves/eleves-list";
    }

    @GetMapping("/nouveau")
    public String showAddForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getFilieres());
        model.addAttribute("allCours", coursService.getAllCours());
        return "/eleves/eleves-formulaire";
    }

    @PostMapping("/save")
    public String saveEleve(@ModelAttribute("eleve") Eleve eleve) {
        eleveService.addEleve(eleve);
        return "redirect:/eleves";
    }

    @GetMapping("/modifier/{id}")
    public String showModifyForm(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        model.addAttribute("filieres", filiereService.getFilieres());
        model.addAttribute("allCours", coursService.getAllCours());
        return "/eleves/eleves-formulaire";
    }

    @GetMapping("/{id}")
    public String voirDetailsEleve(@PathVariable Long id, Model model) {
        Eleve eleve = eleveService.getEleveById(id);
        model.addAttribute("eleve", eleve);
        return "/eleves/eleves-details";
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }
}
