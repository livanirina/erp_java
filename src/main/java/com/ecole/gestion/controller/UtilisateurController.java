package com.ecole.gestion.controller;

import com.ecole.gestion.entity.RoleType;
import com.ecole.gestion.entity.Utilisateur;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.findAll());
        model.addAttribute("pageTitle", "Gestion des Utilisateurs");
        return "utilisateur/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("roles", RoleType.values());
        model.addAttribute("pageTitle", "Ajouter un Utilisateur");
        model.addAttribute("action", "Créer");
        return "utilisateur/form";
    }

    @PostMapping("/nouveau")
    public String create(@Valid @ModelAttribute("utilisateur") Utilisateur utilisateur,
                         BindingResult result, Model model, RedirectAttributes ra) {

        if (!result.hasFieldErrors("username") &&
                utilisateurService.usernameExists(utilisateur.getUsername(), null)) {
            result.rejectValue("username", "exists", "Ce nom d'utilisateur est déjà pris.");
        }
        if (!result.hasFieldErrors("email") &&
                utilisateurService.emailExists(utilisateur.getEmail(), null)) {
            result.rejectValue("email", "exists", "Cet email est déjà utilisé.");
        }

        if (result.hasErrors()) {
            model.addAttribute("roles", RoleType.values());
            model.addAttribute("pageTitle", "Ajouter un Utilisateur");
            model.addAttribute("action", "Créer");
            return "utilisateur/form";
        }

        try {
            utilisateurService.register(utilisateur);
            ra.addFlashAttribute("successMessage", "Utilisateur créé avec succès !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/utilisateurs";
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return utilisateurService.findById(id).map(u -> {
            model.addAttribute("utilisateur", u);
            model.addAttribute("roles", RoleType.values());
            model.addAttribute("pageTitle", "Modifier l'Utilisateur");
            model.addAttribute("action", "Modifier");
            return "utilisateur/form";
        }).orElseGet(() -> {
            ra.addFlashAttribute("errorMessage", "Utilisateur introuvable !");
            return "redirect:/utilisateurs";
        });
    }

    @PostMapping("/modifier/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("utilisateur") Utilisateur utilisateur,
                         BindingResult result, Model model, RedirectAttributes ra) {
        utilisateur.setId(id);

        if (!result.hasFieldErrors("username") &&
                utilisateurService.usernameExists(utilisateur.getUsername(), id)) {
            result.rejectValue("username", "exists", "Ce nom d'utilisateur est déjà pris.");
        }
        if (!result.hasFieldErrors("email") &&
                utilisateurService.emailExists(utilisateur.getEmail(), id)) {
            result.rejectValue("email", "exists", "Cet email est déjà utilisé.");
        }

        if (result.hasErrors()) {
            model.addAttribute("roles", RoleType.values());
            model.addAttribute("pageTitle", "Modifier l'Utilisateur");
            model.addAttribute("action", "Modifier");
            return "utilisateur/form";
        }

        // Conserver l'ancien mot de passe si non renseigné
        if (utilisateur.getPassword() == null || utilisateur.getPassword().isBlank()) {
            utilisateurService.findById(id).ifPresent(old ->
                    utilisateur.setPassword(old.getPassword()));
        } else {
            utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        }

        try {
            utilisateurService.save(utilisateur);
            ra.addFlashAttribute("successMessage", "Utilisateur modifié avec succès !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/utilisateurs";
    }

    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id, RedirectAttributes ra) {
        try {
            utilisateurService.toggleEnabled(id);
            ra.addFlashAttribute("successMessage", "Statut mis à jour.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/utilisateurs";
    }

    @GetMapping("/supprimer/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            utilisateurService.deleteById(id);
            ra.addFlashAttribute("successMessage", "Utilisateur supprimé.");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/utilisateurs";
    }
}
