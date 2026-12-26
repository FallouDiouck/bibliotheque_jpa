package com.l3gl.bibliotheque.service;
import com.l3gl.bibliotheque.entity.Auteur;
import java.util.List;

public interface AuteurService {
    void creerAuteur(Auteur auteur);
    Auteur trouverParId(Long id);
    List<Auteur> listerAuteurs();
    void modifierAuteur(Auteur auteur);
    void supprimerAuteur(Long id);
}