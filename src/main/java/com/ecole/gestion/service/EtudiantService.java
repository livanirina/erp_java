package com.ecole.gestion.service;

import com.ecole.gestion.entity.Etudiant;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.exception.ResourceNotFoundException;
import com.ecole.gestion.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private HistoriqueService historiqueService;

    @Transactional(readOnly = true)
    public List<Etudiant> findAll() { return etudiantRepository.findAll(); }

    @Transactional(readOnly = true)
    public Optional<Etudiant> findById(Long id) { return etudiantRepository.findById(id); }

    @Transactional(readOnly = true)
    public List<Etudiant> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return etudiantRepository.findAll();
        return etudiantRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(keyword, keyword);
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findByFiliereId(Long filiereId) {
        return etudiantRepository.findByFiliereId(filiereId);
    }

    public Etudiant save(Etudiant etudiant) {
        if (etudiantRepository.existsByEmailAndIdNot(etudiant.getEmail(),
                etudiant.getId() == null ? -1L : etudiant.getId())) {
            throw new MetierException("Cet email est déjà utilisé par un autre étudiant.");
        }
        boolean isNew = etudiant.getId() == null;
        if (isNew) {
            etudiant.setNumeroInscription(generateNumero());
            etudiant.setAnneeInscription(Year.now().getValue());
        }
        Etudiant saved = etudiantRepository.save(etudiant);
        historiqueService.enregistrer(isNew ? "CREATE" : "UPDATE", "Etudiant", saved.getId(),
                saved.getNom() + " " + saved.getPrenom());
        return saved;
    }

    public void deleteById(Long id) {
        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        // Interdire la suppression si des notes existent
        if (!e.getNotes().isEmpty()) {
            throw new MetierException("Impossible de supprimer cet étudiant : il possède des notes.");
        }
        etudiantRepository.deleteById(id);
        historiqueService.enregistrer("DELETE", "Etudiant", id, e.getNom() + " " + e.getPrenom());
    }

    private String generateNumero() {
        int annee = Year.now().getValue();
        long count = etudiantRepository.count() + 1;
        return String.format("ETU-%d-%04d", annee, count);
    }
}
