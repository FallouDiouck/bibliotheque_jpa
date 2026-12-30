package com.l3gl.bibliotheque.ui;

import com.l3gl.bibliotheque.config.JPAConfig;
import com.l3gl.bibliotheque.entity.Auteur;
import com.l3gl.bibliotheque.entity.Livre;
import com.l3gl.bibliotheque.service.AuteurService;
import com.l3gl.bibliotheque.dao.GenericDAO;
import com.l3gl.bibliotheque.dao.GenericImplement;
import com.l3gl.bibliotheque.service.LivreService;
import com.l3gl.bibliotheque.service.AuteurServiceImpl;
import com.l3gl.bibliotheque.service.LivreServiceImpl;

public class Main {
    static void main() {
        GenericDAO<Auteur, Long> auteurDao = new GenericImplement<>(Auteur.class);
        GenericDAO<Livre, Long> livreDao = new GenericImplement<>(Livre.class);

        AuteurService auteurService = new AuteurServiceImpl(auteurDao);
        LivreService livreService = new LivreServiceImpl(livreDao, auteurDao);

        try {
            livreService.supprimerLivre(1L);
        } catch (IllegalArgumentException e) {
            System.err.println("Erreur métier : " + e.getMessage());
        } finally {
            JPAConfig.closeEntityManager();
        }
    }
}
