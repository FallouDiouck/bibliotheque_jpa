package com.l3gl.bibliotheque.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String isbn;
    private String anneePublication;
    private Boolean disponible;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auteur_id", nullable = false)
    private Auteur auteur;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "livre")
    private List<Emprunt> emprunt;
}
