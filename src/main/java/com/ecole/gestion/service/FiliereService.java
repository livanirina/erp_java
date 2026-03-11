package com.ecole.gestion.service;

import com.ecole.gestion.entity.Filiere;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.exception.ResourceNotFoundException;
import com.ecole.gestion.repository.EtudiantRepository;
import com.ecole.gestion.repository.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FiliereService {

    @Autowired
    private FiliereRepository filiereRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private HistoriqueService historiqueService;

    @Transactional(readOnly = true)
    public List<Filiere> findAll() { return filiereRepository.findAll(); }

    @Transactional(readOnly = true)
    public Optional<Filiere> findById(Long id) { return filiereRepository.findById(id); }

    @Transactional(readOnly = true)
    public List<Filiere> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return filiereRepository.findAll();
        return filiereRepository.findByNomContainingIgnoreCase(keyword);
    }

    public Filiere save(Filiere filiere) {
        Long excludeId = filiere.getId() == null ? -1L : filiere.getId();
        if (filiereRepository.existsByNomAndIdNot(filiere.getNom(), excludeId)) {
            throw new MetierException("Une filière avec ce nom existe déjà.");
        }
        boolean isNew = filiere.getId() == null;
        Filiere saved = filiereRepository.save(filiere);
        historiqueService.enregistrer(isNew ? "CREATE" : "UPDATE", "Filiere", saved.getId(), saved.getNom());
        return saved;
    }

    public void deleteById(Long id) {
        Filiere f = filiereRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filière introuvable"));
        // Interdire la suppression si des étudiants sont associés
        if (etudiantRepository.countByFiliereId(id) > 0) {
            throw new MetierException("Impossible de supprimer cette filière : des étudiants y sont inscrits.");
        }
        filiereRepository.deleteById(id);
        historiqueService.enregistrer("DELETE", "Filiere", id, f.getNom());
    }
}
