package com.ecole.gestion.controller;

import com.ecole.gestion.entity.Matiere;
import com.ecole.gestion.entity.RoleType;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.service.MatiereService;
import com.ecole.gestion.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matieres")
public class MatiereController {

    @Autowired private MatiereService matiereService;
    @Autowired private UtilisateurService utilisateurService;

    @GetMapping
    public String list(Model model, @RequestParam(required = false) String keyword) {
        model.addAttribute("matieres", matiereService.search(keyword));
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "Gestion des Matières");
        return "matiere/list";
    }

    @GetMapping("/nouveau")
    public String showCreate(Model model) {
        model.addAttribute("matiere", new Matiere());
        model.addAttribute("enseignants", utilisateurService.findByRole(RoleType.ROLE_ENSEIGNANT));
        model.addAttribute("pageTitle", "Ajouter une Matière");
        model.addAttribute("action", "Créer");
        return "matiere/form";
    }

    @PostMapping("/nouveau")
    public String create(@Valid @ModelAttribute Matiere matiere, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("enseignants", utilisateurService.findByRole(RoleType.ROLE_ENSEIGNANT));
            model.addAttribute("pageTitle", "Ajouter une Matière");
            model.addAttribute("action", "Créer");
            return "matiere/form";
        }
        try {
            matiereService.save(matiere);
            ra.addFlashAttribute("successMessage", "Matière ajoutée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/matieres";
    }

    @GetMapping("/modifier/{id}")
    public String showEdit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return matiereService.findById(id).map(m -> {
            model.addAttribute("matiere", m);
            model.addAttribute("enseignants", utilisateurService.findByRole(RoleType.ROLE_ENSEIGNANT));
            model.addAttribute("pageTitle", "Modifier la Matière");
            model.addAttribute("action", "Modifier");
            return "matiere/form";
        }).orElseGet(() -> { ra.addFlashAttribute("errorMessage", "Matière introuvable !"); return "redirect:/matieres"; });
    }

    @PostMapping("/modifier/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Matiere matiere,
                         BindingResult result, Model model, RedirectAttributes ra) {
        matiere.setId(id);
        if (result.hasErrors()) {
            model.addAttribute("enseignants", utilisateurService.findByRole(RoleType.ROLE_ENSEIGNANT));
            model.addAttribute("pageTitle", "Modifier la Matière");
            model.addAttribute("action", "Modifier");
            return "matiere/form";
        }
        try {
            matiereService.save(matiere);
            ra.addFlashAttribute("successMessage", "Matière modifiée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/matieres";
    }

    @GetMapping("/supprimer/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            matiereService.deleteById(id);
            ra.addFlashAttribute("successMessage", "Matière supprimée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/matieres";
    }
}
