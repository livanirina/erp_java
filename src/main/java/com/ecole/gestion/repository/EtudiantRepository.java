package com.ecole.gestion.repository;

import com.ecole.gestion.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
    List<Etudiant> findByFiliereId(Long filiereId);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    Optional<Etudiant> findByNumeroInscription(String numero);

    @Query("SELECT COUNT(e) FROM Etudiant e WHERE e.filiere.id = :filiereId")
    Long countByFiliereId(@Param("filiereId") Long filiereId);
}
