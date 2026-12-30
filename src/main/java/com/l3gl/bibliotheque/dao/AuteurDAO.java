package com.l3gl.bibliotheque.dao;

import com.l3gl.bibliotheque.entity.Auteur;

public class AuteurDAO extends GenericImplement<Auteur,Long> {
    public AuteurDAO(Class<Auteur> entityClass) {
        super(entityClass);
    }
}
