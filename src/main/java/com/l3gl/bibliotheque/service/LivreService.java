package com.l3gl.bibliotheque.service;

import com.l3gl.bibliotheque.entity.Livre;
import java.util.List;

public interface LivreService {
    void ajouterLivre(Livre livre, Long auteurId);
    Livre trouverParId(Long id);
    List<Livre> listerLivres();
    void modifierLivre(Livre livre);
    void supprimerLivre(Long id);
}

