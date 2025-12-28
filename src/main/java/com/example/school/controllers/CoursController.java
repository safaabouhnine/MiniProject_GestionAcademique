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
    public String getCours(Model model) {
        model.addAttribute("listeCours", coursService.getAllCours());
        return "/cours/cours-list";
    }
    @GetMapping("/nouveau")
    public String showAddForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getFilieres());
        return "/cours/cours-formulaire";
    }

    @GetMapping("/modifier/{id}")
    public String showModifyForm(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursService.getCoursById(id));
        model.addAttribute("filieres", filiereService.getFilieres());
        return "/cours/cours-formulaire";
    }
    @PostMapping("/save")
    public String saveCours(@ModelAttribute("cours") Cours cours) {
        coursService.saveCours(cours);
        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }

}
