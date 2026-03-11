package com.ecole.gestion.repository;

import com.ecole.gestion.entity.HistoriqueOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoriqueRepository extends JpaRepository<HistoriqueOperation, Long> {
    List<HistoriqueOperation> findTop50ByOrderByDateOperationDesc();
    List<HistoriqueOperation> findByUtilisateurUsernameOrderByDateOperationDesc(String username);
    List<HistoriqueOperation> findByEntiteOrderByDateOperationDesc(String entite);
}
