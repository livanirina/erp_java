package com.ecole.gestion.controller;

import com.ecole.gestion.entity.RoleType;
import com.ecole.gestion.entity.Utilisateur;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UtilisateurService utilisateurService;

    // ─── Login ────────────────────────────────────────────────────
    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {
        if (error != null) model.addAttribute("errorMessage", "Nom d'utilisateur ou mot de passe incorrect.");
        if (logout != null) model.addAttribute("successMessage", "Vous avez été déconnecté avec succès.");
        model.addAttribute("pageTitle", "Connexion");
        return "auth/login";
    }

    // ─── Register ─────────────────────────────────────────────────
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("roles", new RoleType[]{
                RoleType.ROLE_ENSEIGNANT, RoleType.ROLE_ETUDIANT
        });
        model.addAttribute("pageTitle", "Inscription");
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("utilisateur") Utilisateur utilisateur,
                           BindingResult result,
                           Model model) {

        if (utilisateurService.usernameExists(utilisateur.getUsername(), null)) {
            result.rejectValue("username", "username.exists", "Ce nom d'utilisateur est déjà pris.");
        }
        if (utilisateurService.emailExists(utilisateur.getEmail(), null)) {
            result.rejectValue("email", "email.exists", "Cet email est déjà utilisé.");
        }
        // Le rôle RESPONSABLE ne peut pas s'inscrire librement
        if (utilisateur.getRole() == RoleType.ROLE_RESPONSABLE) {
            result.rejectValue("role", "role.invalid", "Ce rôle ne peut pas être sélectionné à l'inscription.");
        }

        if (result.hasErrors()) {
            model.addAttribute("roles", new RoleType[]{
                    RoleType.ROLE_ENSEIGNANT, RoleType.ROLE_ETUDIANT
            });
            model.addAttribute("pageTitle", "Inscription");
            return "auth/register";
        }

        try {
            utilisateurService.register(utilisateur);
            return "redirect:/auth/login?registered=true";
        } catch (MetierException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("roles", new RoleType[]{
                    RoleType.ROLE_ENSEIGNANT, RoleType.ROLE_ETUDIANT
            });
            model.addAttribute("pageTitle", "Inscription");
            return "auth/register";
        }
    }

    // ─── Accès refusé ─────────────────────────────────────────────
    @GetMapping("/acces-refuse")
    public String accesRefuse(Model model) {
        model.addAttribute("pageTitle", "Accès refusé");
        return "auth/acces-refuse";
    }
}
