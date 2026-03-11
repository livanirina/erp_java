package com.ecole.gestion.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "matieres")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString(exclude = "notes")
public class Matiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la matière est obligatoire")
    @Size(min = 2, max = 100)
    @Column(nullable = false, unique = true, length = 100)
    private String nom;

    @Size(max = 10)
    @Column(length = 10)
    private String code;

    @NotNull(message = "Le coefficient est obligatoire")
    @DecimalMin(value = "0.5", message = "Le coefficient doit être au moins 0.5")
    @DecimalMax(value = "10.0", message = "Le coefficient ne peut pas dépasser 10")
    @Column(nullable = false)
    private Double coefficient = 1.0;

    @Size(max = 255)
    private String description;

    // Enseignant responsable de la matière
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enseignant_id")
    private Utilisateur enseignant;

    @OneToMany(mappedBy = "matiere", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Note> notes = new ArrayList<>();
}
