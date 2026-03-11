package com.ecole.gestion.controller;

import com.ecole.gestion.entity.Filiere;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.service.FiliereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired private FiliereService filiereService;

    @GetMapping
    public String list(Model model, @RequestParam(required = false) String keyword) {
        model.addAttribute("filieres", filiereService.search(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "Gestion des Filières");
        return "filiere/list";
    }

    @GetMapping("/nouveau")
    public String showCreate(Model model) {
        model.addAttribute("filiere", new Filiere());
        model.addAttribute("pageTitle", "Ajouter une Filière");
        model.addAttribute("action", "Créer");
        return "filiere/form";
    }

    @PostMapping("/nouveau")
    public String create(@Valid @ModelAttribute Filiere filiere, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Ajouter une Filière");
            model.addAttribute("action", "Créer");
            return "filiere/form";
        }
        try {
            filiereService.save(filiere);
            ra.addFlashAttribute("successMessage", "Filière ajoutée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/filieres";
    }

    @GetMapping("/modifier/{id}")
    public String showEdit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return filiereService.findById(id).map(f -> {
            model.addAttribute("filiere", f);
            model.addAttribute("pageTitle", "Modifier la Filière");
            model.addAttribute("action", "Modifier");
            return "filiere/form";
        }).orElseGet(() -> { ra.addFlashAttribute("errorMessage", "Filière introuvable !"); return "redirect:/filieres"; });
    }

    @PostMapping("/modifier/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Filiere filiere,
                         BindingResult result, Model model, RedirectAttributes ra) {
        filiere.setId(id);
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Modifier la Filière");
            model.addAttribute("action", "Modifier");
            return "filiere/form";
        }
        try {
            filiereService.save(filiere);
            ra.addFlashAttribute("successMessage", "Filière modifiée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/filieres";
    }

    @GetMapping("/supprimer/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            filiereService.deleteById(id);
            ra.addFlashAttribute("successMessage", "Filière supprimée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/filieres";
    }
}
