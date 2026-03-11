package com.ecole.gestion.service;

import com.ecole.gestion.entity.Matiere;
import com.ecole.gestion.exception.MetierException;
import com.ecole.gestion.exception.ResourceNotFoundException;
import com.ecole.gestion.repository.MatiereRepository;
import com.ecole.gestion.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MatiereService {

    @Autowired
    private MatiereRepository matiereRepository;

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private HistoriqueService historiqueService;

    @Transactional(readOnly = true)
    public List<Matiere> findAll() { return matiereRepository.findAll(); }

    @Transactional(readOnly = true)
    public Optional<Matiere> findById(Long id) { return matiereRepository.findById(id); }

    @Transactional(readOnly = true)
    public List<Matiere> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return matiereRepository.findAll();
        return matiereRepository.findByNomContainingIgnoreCase(keyword);
    }

    @Transactional(readOnly = true)
    public List<Matiere> findByEnseignant(Long enseignantId) {
        return matiereRepository.findByEnseignantId(enseignantId);
    }

    public Matiere save(Matiere matiere) {
        Long excludeId = matiere.getId() == null ? -1L : matiere.getId();
        if (matiereRepository.existsByNomAndIdNot(matiere.getNom(), excludeId)) {
            throw new MetierException("Une matière avec ce nom existe déjà.");
        }
        boolean isNew = matiere.getId() == null;
        Matiere saved = matiereRepository.save(matiere);
        historiqueService.enregistrer(isNew ? "CREATE" : "UPDATE", "Matiere", saved.getId(), saved.getNom());
        return saved;
    }

    public void deleteById(Long id) {
        Matiere m = matiereRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matière introuvable"));
        if (!noteRepository.findByMatiereId(id).isEmpty()) {
            throw new MetierException("Impossible de supprimer cette matière : des notes y sont associées.");
        }
        matiereRepository.deleteById(id);
        historiqueService.enregistrer("DELETE", "Matiere", id, m.getNom());
    }
}
