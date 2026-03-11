package com.ecole.gestion.service;

import com.ecole.gestion.entity.*;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.exception.ResourceNotFoundException;
import com.ecole.gestion.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private HistoriqueService historiqueService;

    @Transactional(readOnly = true)
    public List<Note> findAll() { return noteRepository.findAll(); }

    @Transactional(readOnly = true)
    public Optional<Note> findById(Long id) { return noteRepository.findById(id); }

    @Transactional(readOnly = true)
    public List<Note> findByEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantIdOrderByMatiere(etudiantId);
    }

    @Transactional(readOnly = true)
    public List<Note> findByStatut(StatutNote statut) {
        return noteRepository.findByStatut(statut);
    }

    @Transactional(readOnly = true)
    public Double getMoyenneEtudiant(Long etudiantId) {
        return noteRepository.calculerMoyenneEtudiant(etudiantId);
    }

    // ─── Création / Modification ───────────────────────────────────
    public Note save(Note note) {
        Long excludeId = note.getId() == null ? -1L : note.getId();

        // Vérifier unicité étudiant+matière
        if (noteRepository.existsByEtudiantIdAndMatiereIdAndIdNot(
                note.getEtudiant().getId(), note.getMatiere().getId(), excludeId)) {
            throw new MetierException("Une note pour cet étudiant dans cette matière existe déjà.");
        }

        // La modification n'est autorisée que si la note est encore EN_COURS
        if (note.getId() != null) {
            Note existing = noteRepository.findById(note.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Note introuvable"));
            if (existing.getStatut() != StatutNote.EN_COURS) {
                throw new MetierException("Impossible de modifier une note déjà validée ou annulée.");
            }
        }

        // Associer l'enseignant connecté
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        utilisateurRepository.findByUsername(username).ifPresent(note::setEnseignant);

        boolean isNew = note.getId() == null;
        note.setStatut(StatutNote.EN_COURS);
        Note saved = noteRepository.save(note);

        historiqueService.enregistrer(isNew ? "CREATE" : "UPDATE", "Note", saved.getId(),
                "Note " + saved.getValeur() + "/20 pour étudiant#" + saved.getEtudiant().getId()
                        + " matière#" + saved.getMatiere().getId());
        return saved;
    }

    // ─── Workflow : VALIDER (RESPONSABLE uniquement) ───────────────
    public Note valider(Long noteId) {
        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new ResourceNotFoundException("Note introuvable"));

        if (note.getStatut() != StatutNote.EN_COURS) {
            throw new MetierException("Seules les notes EN_COURS peuvent être validées.");
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur valideur = utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        note.setStatut(StatutNote.VALIDE);
        note.setDateValidation(LocalDateTime.now());
        note.setValideur(valideur);
        Note saved = noteRepository.save(note);

        historiqueService.enregistrer("VALIDER", "Note", noteId,
                "Validation note#" + noteId + " par " + username);
        return saved;
    }

    // ─── Workflow : ANNULER (RESPONSABLE uniquement) ───────────────
    public Note annuler(Long noteId) {
        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new ResourceNotFoundException("Note introuvable"));

        if (note.getStatut() == StatutNote.ANNULE) {
            throw new MetierException("Cette note est déjà annulée.");
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Utilisateur valideur = utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        note.setStatut(StatutNote.ANNULE);
        note.setValideur(valideur);
        Note saved = noteRepository.save(note);

        historiqueService.enregistrer("ANNULER", "Note", noteId,
                "Annulation note#" + noteId + " par " + username);
        return saved;
    }

    // ─── Suppression (EN_COURS uniquement) ────────────────────────
    public void deleteById(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Note introuvable"));

        if (note.getStatut() != StatutNote.EN_COURS) {
            throw new MetierException("Impossible de supprimer une note validée ou annulée.");
        }

        noteRepository.deleteById(id);
        historiqueService.enregistrer("DELETE", "Note", id, "Suppression note#" + id);
    }

    // ─── Notes d'un étudiant connecté ─────────────────────────────
    @Transactional(readOnly = true)
    public List<Note> findMesNotes(String username) {
        return utilisateurRepository.findByUsername(username)
                .map(u -> u.getEtudiant() != null
                        ? noteRepository.findByEtudiantIdOrderByMatiere(u.getEtudiant().getId())
                        : List.<Note>of())
                .orElse(List.of());
    }
}
