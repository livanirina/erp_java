package com.ecole.gestion.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "historique_operations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class HistoriqueOperation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String action;          // CREATE, UPDATE, DELETE, VALIDER, ANNULER, LOGIN, REGISTER

    @Column(nullable = false, length = 50)
    private String entite;          // Etudiant, Note, Matiere, etc.

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(length = 100)
    private String utilisateurUsername;

    @Column(length = 30)
    private String utilisateurRole;

    @Column(columnDefinition = "TEXT")
    private String details;

    @Column(name = "date_operation", nullable = false)
    private LocalDateTime dateOperation;

    @PrePersist
    public void prePersist() {
        this.dateOperation = LocalDateTime.now();
    }
}
