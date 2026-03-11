package com.ecole.gestion.controller;

import com.ecole.gestion.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired private EtudiantService etudiantService;
    @Autowired private FiliereService filiereService;
    @Autowired private MatiereService matiereService;
    @Autowired private NoteService noteService;
    @Autowired private UtilisateurService utilisateurService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalEtudiants",   etudiantService.findAll().size());
        model.addAttribute("totalFilieres",    filiereService.findAll().size());
        model.addAttribute("totalMatieres",    matiereService.findAll().size());
        model.addAttribute("totalNotes",       noteService.findAll().size());
        model.addAttribute("totalUtilisateurs",utilisateurService.findAll().size());
        model.addAttribute("notesEnCours",     noteService.findAll().stream()
                .filter(n -> n.getStatut().name().equals("EN_COURS")).count());
        model.addAttribute("pageTitle", "Tableau de Bord");
        return "home";
    }
}
