package com.ecole.gestion.controller;

import com.ecole.gestion.entity.Etudiant;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.service.EtudiantService;
import com.ecole.gestion.service.FiliereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired private EtudiantService etudiantService;
    @Autowired private FiliereService filiereService;

    @GetMapping
    public String list(Model model, @RequestParam(required = false) String keyword) {
        model.addAttribute("etudiants", etudiantService.search(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "Gestion des Étudiants");
        return "etudiant/list";
    }

    @GetMapping("/nouveau")
    public String showCreate(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("filieres", filiereService.findAll());
        model.addAttribute("pageTitle", "Ajouter un Étudiant");
        model.addAttribute("action", "Créer");
        return "etudiant/form";
    }

    @PostMapping("/nouveau")
    public String create(@Valid @ModelAttribute Etudiant etudiant, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("filieres", filiereService.findAll());
            model.addAttribute("pageTitle", "Ajouter un Étudiant");
            model.addAttribute("action", "Créer");
            return "etudiant/form";
        }
        try {
            etudiantService.save(etudiant);
            ra.addFlashAttribute("successMessage", "Étudiant ajouté avec succès !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/etudiants";
    }

    @GetMapping("/modifier/{id}")
    public String showEdit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return etudiantService.findById(id).map(e -> {
            model.addAttribute("etudiant", e);
            model.addAttribute("filieres", filiereService.findAll());
            model.addAttribute("pageTitle", "Modifier l'Étudiant");
            model.addAttribute("action", "Modifier");
            return "etudiant/form";
        }).orElseGet(() -> { ra.addFlashAttribute("errorMessage", "Étudiant introuvable !"); return "redirect:/etudiants"; });
    }

    @PostMapping("/modifier/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Etudiant etudiant,
                         BindingResult result, Model model, RedirectAttributes ra) {
        etudiant.setId(id);
        if (result.hasErrors()) {
            model.addAttribute("filieres", filiereService.findAll());
            model.addAttribute("pageTitle", "Modifier l'Étudiant");
            model.addAttribute("action", "Modifier");
            return "etudiant/form";
        }
        try {
            etudiantService.save(etudiant);
            ra.addFlashAttribute("successMessage", "Étudiant modifié avec succès !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/etudiants";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return etudiantService.findById(id).map(e -> {
            model.addAttribute("etudiant", e);
            model.addAttribute("pageTitle", "Détail Étudiant");
            return "etudiant/detail";
        }).orElseGet(() -> { ra.addFlashAttribute("errorMessage", "Étudiant introuvable !"); return "redirect:/etudiants"; });
    }

    @GetMapping("/supprimer/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            etudiantService.deleteById(id);
            ra.addFlashAttribute("successMessage", "Étudiant supprimé avec succès !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/etudiants";
    }
}
