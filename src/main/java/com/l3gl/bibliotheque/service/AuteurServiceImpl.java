package com.l3gl.bibliotheque.service;

import com.l3gl.bibliotheque.dao.GenericDAO;
import com.l3gl.bibliotheque.entity.Auteur;

import java.util.List;
import java.util.Objects;

public class AuteurServiceImpl implements AuteurService {

    private final GenericDAO<Auteur, Long> auteurDao;

    public AuteurServiceImpl(GenericDAO<Auteur, Long> auteurDao) {
        this.auteurDao = Objects.requireNonNull(auteurDao, "auteurDao ne doit pas être null");
    }

    @Override
    public void creerAuteur(Auteur auteur) {
        validerAuteur(auteur, false);
        auteurDao.save(auteur);
    }

    @Override
    public Auteur trouverParId(Long id) {
        validerId(id, "auteur");
        Auteur auteur = auteurDao.findById(id);
        if (auteur == null) {
            throw new IllegalArgumentException("Aucun auteur trouvé avec l'ID : " + id);
        }
        return auteur;
    }

    @Override
    public List<Auteur> listerAuteurs() {
        return auteurDao.findAll();
    }

    @Override
    public void modifierAuteur(Auteur auteur) {
        validerAuteur(auteur, true);
        trouverParId(auteur.getId());
        auteurDao.update(auteur);
    }

    @Override
    public void supprimerAuteur(Long id) {
        Auteur existant = trouverParId(id);
        auteurDao.delete(existant);
    }

    private void validerAuteur(Auteur auteur, boolean exigeId) {
        if (auteur == null) {
            throw new IllegalArgumentException("L'auteur ne peut pas être null.");
        }
        if (exigeId && auteur.getId() == null) {
            throw new IllegalArgumentException("L'ID de l'auteur est obligatoire pour la modification.");
        }
        if (estVide(auteur.getNom()) || estVide(auteur.getPrenom())) {
            throw new IllegalArgumentException("Le nom et le prénom de l'auteur sont obligatoires.");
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
