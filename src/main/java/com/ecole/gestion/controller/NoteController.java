package com.ecole.gestion.controller;

import com.ecole.gestion.entity.Note;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/notes")
public class NoteController {

    @Autowired private NoteService noteService;
    @Autowired private EtudiantService etudiantService;
    @Autowired private MatiereService matiereService;

    // ─── Liste (tous les rôles) ────────────────────────────────────
    @GetMapping
    public String list(Model model) {
        model.addAttribute("notes", noteService.findAll());
        model.addAttribute("pageTitle", "Liste des Notes");
        return "note/list";
    }

    // ─── Mes notes (ETUDIANT uniquement) ──────────────────────────
    @GetMapping("/mes-notes")
    public String mesNotes(Authentication auth, Model model) {
        model.addAttribute("notes", noteService.findMesNotes(auth.getName()));
        model.addAttribute("pageTitle", "Mes Notes");
        return "note/mes-notes";
    }

    // ─── Formulaire création (ENSEIGNANT / RESPONSABLE) ───────────
    @GetMapping("/nouveau")
    public String showCreate(Model model) {
        model.addAttribute("note", new Note());
        model.addAttribute("etudiants", etudiantService.findAll());
        model.addAttribute("matieres", matiereService.findAll());
        model.addAttribute("pageTitle", "Ajouter une Note");
        model.addAttribute("action", "Créer");
        return "note/form";
    }

    @PostMapping("/nouveau")
    public String create(@Valid @ModelAttribute Note note, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("etudiants", etudiantService.findAll());
            model.addAttribute("matieres", matiereService.findAll());
            model.addAttribute("pageTitle", "Ajouter une Note");
            model.addAttribute("action", "Créer");
            return "note/form";
        }
        try {
            noteService.save(note);
            ra.addFlashAttribute("successMessage", "Note enregistrée (EN COURS de validation) !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/notes";
    }

    // ─── Formulaire modification ───────────────────────────────────
    @GetMapping("/modifier/{id}")
    public String showEdit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return noteService.findById(id).map(n -> {
            model.addAttribute("note", n);
            model.addAttribute("etudiants", etudiantService.findAll());
            model.addAttribute("matieres", matiereService.findAll());
            model.addAttribute("pageTitle", "Modifier la Note");
            model.addAttribute("action", "Modifier");
            return "note/form";
        }).orElseGet(() -> { ra.addFlashAttribute("errorMessage", "Note introuvable !"); return "redirect:/notes"; });
    }

    @PostMapping("/modifier/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Note note,
                         BindingResult result, Model model, RedirectAttributes ra) {
        note.setId(id);
        if (result.hasErrors()) {
            model.addAttribute("etudiants", etudiantService.findAll());
            model.addAttribute("matieres", matiereService.findAll());
            model.addAttribute("pageTitle", "Modifier la Note");
            model.addAttribute("action", "Modifier");
            return "note/form";
        }
        try {
            noteService.save(note);
            ra.addFlashAttribute("successMessage", "Note modifiée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/notes";
    }

    // ─── Workflow : VALIDER (RESPONSABLE) ─────────────────────────
    @GetMapping("/valider/{id}")
    public String valider(@PathVariable Long id, RedirectAttributes ra) {
        try {
            noteService.valider(id);
            ra.addFlashAttribute("successMessage", "Note validée avec succès !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/notes";
    }

    // ─── Workflow : ANNULER (RESPONSABLE) ─────────────────────────
    @GetMapping("/annuler/{id}")
    public String annuler(@PathVariable Long id, RedirectAttributes ra) {
        try {
            noteService.annuler(id);
            ra.addFlashAttribute("successMessage", "Note annulée.");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/notes";
    }

    // ─── Suppression ──────────────────────────────────────────────
    @GetMapping("/supprimer/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            noteService.deleteById(id);
            ra.addFlashAttribute("successMessage", "Note supprimée !");
        } catch (MetierException e) {
            ra.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/notes";
    }
}
