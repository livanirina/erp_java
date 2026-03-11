package com.ecole.gestion.repository;

import com.ecole.gestion.entity.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Long> {
    boolean existsByNom(String nom);
    boolean existsByNomAndIdNot(String nom, Long id);
    List<Matiere> findByNomContainingIgnoreCase(String nom);
    List<Matiere> findByEnseignantId(Long enseignantId);
}
