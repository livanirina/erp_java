package com.ecole.gestion.repository;

import com.ecole.gestion.entity.Note;
import com.ecole.gestion.entity.StatutNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByEtudiantId(Long etudiantId);

    List<Note> findByMatiereId(Long matiereId);

    List<Note> findByEnseignantId(Long enseignantId);

    List<Note> findByStatut(StatutNote statut);

    boolean existsByEtudiantIdAndMatiereId(Long etudiantId, Long matiereId);

    boolean existsByEtudiantIdAndMatiereIdAndIdNot(Long etudiantId, Long matiereId, Long id);

    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :etudiantId AND n.statut = 'VALIDE'")
    Double calculerMoyenneEtudiant(@Param("etudiantId") Long etudiantId);

    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.matiere.id = :matiereId AND n.statut = 'VALIDE'")
    Double calculerMoyenneMatiere(@Param("matiereId") Long matiereId);

    @Query("SELECT n FROM Note n WHERE n.etudiant.id = :etudiantId ORDER BY n.matiere.nom ASC")
    List<Note> findByEtudiantIdOrderByMatiere(@Param("etudiantId") Long etudiantId);
}
