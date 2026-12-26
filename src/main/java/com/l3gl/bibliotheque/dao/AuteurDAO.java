package com.l3gl.bibliotheque.dao;

import com.l3gl.bibliotheque.entity.Auteur;
import com.l3gl.bibliotheque.service.GenericImplement;

public class AuteurDAO extends GenericImplement<Auteur,Long> {
    public AuteurDAO(Class<Auteur> entityClass) {
        super(entityClass);
    }
}
