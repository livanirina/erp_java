package com.ecole.gestion.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "filieres")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString(exclude = "etudiants")
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la filière est obligatoire")
    @Size(min = 2, max = 100)
    @Column(nullable = false, unique = true, length = 100)
    private String nom;

    @Size(max = 10)
    @Column(length = 10)
    private String code;

    @Size(max = 255)
    private String description;

    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Etudiant> etudiants = new ArrayList<>();
}
