package com.l3gl.bibliotheque.dao;

import com.l3gl.bibliotheque.entity.Livre;

public class LivreDAO extends GenericImplement<Livre,Long> {
    public LivreDAO(Class<Livre> entityClass) {
        super(entityClass);
    }
}
