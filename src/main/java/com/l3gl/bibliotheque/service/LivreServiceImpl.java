package com.l3gl.bibliotheque.service;

import com.l3gl.bibliotheque.dao.GenericDAO;
import com.l3gl.bibliotheque.entity.Auteur;
import com.l3gl.bibliotheque.entity.Livre;

import java.util.List;
import java.util.Objects;

public class LivreServiceImpl implements LivreService {

    private final GenericDAO<Livre, Long> livreDao;
    private final GenericDAO<Auteur, Long> auteurDao;

    public LivreServiceImpl(GenericDAO<Livre, Long> livreDao, GenericDAO<Auteur, Long> auteurDao) {
        this.livreDao = Objects.requireNonNull(livreDao, "livreDao ne doit pas être null");
        this.auteurDao = Objects.requireNonNull(auteurDao, "auteurDao ne doit pas être null");
    }

    @Override
    public void ajouterLivre(Livre livre, Long auteurId) {
        validerLivre(livre, false);
        Auteur auteur = recupererAuteurExistant(auteurId);

        livre.setAuteur(auteur);
        if (livre.getDisponible() == null) {
            livre.setDisponible(Boolean.TRUE);
        }
        livreDao.save(livre);
    }

    @Override
    public Livre trouverParId(Long id) {
        validerId(id, "livre");
        Livre livre = livreDao.findById(id);
        if (livre == null) {
            throw new IllegalArgumentException("Aucun livre trouvé avec l'ID : " + id);
        }
        return livre;
    }

    @Override
    public List<Livre> listerLivres() {
        return livreDao.findAll();
    }

    @Override
    public void modifierLivre(Livre livre) {
        validerLivre(livre, true);
        Livre existant = trouverParId(livre.getId());

        Long auteurId = (livre.getAuteur() != null) ? livre.getAuteur().getId() : null;
        if (auteurId != null) {
            livre.setAuteur(recupererAuteurExistant(auteurId));
        } else {
            livre.setAuteur(existant.getAuteur());
        }

        if (livre.getDisponible() == null) {
            livre.setDisponible(existant.getDisponible());
        }
        livreDao.update(livre);
    }

    @Override
    public void supprimerLivre(Long id) {
        Livre existant = trouverParId(id);
        livreDao.delete(existant);
    }

    private Auteur recupererAuteurExistant(Long auteurId) {
        validerId(auteurId, "auteur");
        Auteur auteur = auteurDao.findById(auteurId);
        if (auteur == null) {
            throw new IllegalArgumentException("Auteur introuvable pour l'ID : " + auteurId);
        }
        return auteur;
    }

    private void validerLivre(Livre livre, boolean exigeId) {
        if (livre == null) {
            throw new IllegalArgumentException("Le livre ne peut pas être null.");
        }
        if (exigeId && livre.getId() == null) {
            throw new IllegalArgumentException("L'ID du livre est obligatoire pour la modification.");
        }
        if (estVide(livre.getTitre())) {
            throw new IllegalArgumentException("Le titre du livre est obligatoire.");
        }
        if (estVide(livre.getIsbn())) {
            throw new IllegalArgumentException("L'ISBN du livre est obligatoire.");
        }
    }

    private void validerId(Long id, String cible) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID " + cible + " invalide : " + id);
        }
    }

    private boolean estVide(String valeur) {
        return valeur == null || valeur.trim().isEmpty();
    }
}
