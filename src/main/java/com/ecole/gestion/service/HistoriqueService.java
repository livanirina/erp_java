package com.ecole.gestion.service;

import com.ecole.gestion.entity.HistoriqueOperation;
import com.ecole.gestion.repository.HistoriqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HistoriqueService {

    @Autowired
    private HistoriqueRepository historiqueRepository;

    public void enregistrer(String action, String entite, Long entiteId, String details) {
        String username = "system";
        String role = "";
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            username = auth.getName();
            if (!auth.getAuthorities().isEmpty()) {
                role = auth.getAuthorities().iterator().next().getAuthority();
            }
        }

        HistoriqueOperation h = new HistoriqueOperation();
        h.setAction(action);
        h.setEntite(entite);
        h.setEntiteId(entiteId);
        h.setUtilisateurUsername(username);
        h.setUtilisateurRole(role);
        h.setDetails(details);
        historiqueRepository.save(h);
    }

    @Transactional(readOnly = true)
    public List<HistoriqueOperation> findRecents() {
        return historiqueRepository.findTop50ByOrderByDateOperationDesc();
    }

    @Transactional(readOnly = true)
    public List<HistoriqueOperation> findAll() {
        return historiqueRepository.findAll();
    }
}
