package com.ecole.gestion.service;

import com.ecole.gestion.entity.RoleType;
import com.ecole.gestion.entity.Utilisateur;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.exception.ResourceNotFoundException;
import com.ecole.gestion.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private HistoriqueService historiqueService;

    // ─── Register ─────────────────────────────────────────────────
    public Utilisateur register(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByUsername(utilisateur.getUsername())) {
            throw new MetierException("Ce nom d'utilisateur est déjà pris.");
        }
        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new MetierException("Cet email est déjà utilisé.");
        }
        utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        utilisateur.setEnabled(true);
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        historiqueService.enregistrer("REGISTER", "Utilisateur", saved.getId(),
                "Inscription : " + saved.getUsername() + " [" + saved.getRole() + "]");
        return saved;
    }

    // ─── CRUD ─────────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Utilisateur> findById(Long id) {
        return utilisateurRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Utilisateur> findByUsername(String username) {
        return utilisateurRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public List<Utilisateur> findByRole(RoleType role) {
        return utilisateurRepository.findByRole(role);
    }

    public Utilisateur save(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByUsernameAndIdNot(utilisateur.getUsername(), utilisateur.getId())) {
            throw new MetierException("Ce nom d'utilisateur est déjà pris.");
        }
        if (utilisateurRepository.existsByEmailAndIdNot(utilisateur.getEmail(), utilisateur.getId())) {
            throw new MetierException("Cet email est déjà utilisé.");
        }
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        historiqueService.enregistrer("UPDATE", "Utilisateur", saved.getId(),
                "Modification compte : " + saved.getUsername());
        return saved;
    }

    public void toggleEnabled(Long id) {
        Utilisateur u = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        u.setEnabled(!u.isEnabled());
        utilisateurRepository.save(u);
        historiqueService.enregistrer(u.isEnabled() ? "ACTIVER" : "DESACTIVER",
                "Utilisateur", id, "Compte : " + u.getUsername());
    }

    public void deleteById(Long id) {
        Utilisateur u = utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        utilisateurRepository.deleteById(id);
        historiqueService.enregistrer("DELETE", "Utilisateur", id,
                "Suppression compte : " + u.getUsername());
    }

    public boolean usernameExists(String username, Long excludeId) {
        if (excludeId != null) return utilisateurRepository.existsByUsernameAndIdNot(username, excludeId);
        return utilisateurRepository.existsByUsername(username);
    }

    public boolean emailExists(String email, Long excludeId) {
        if (excludeId != null) return utilisateurRepository.existsByEmailAndIdNot(email, excludeId);
        return utilisateurRepository.existsByEmail(email);
    }
}
