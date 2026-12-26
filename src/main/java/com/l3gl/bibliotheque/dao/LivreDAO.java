package com.l3gl.bibliotheque.dao;

import com.l3gl.bibliotheque.entity.Livre;
import com.l3gl.bibliotheque.service.GenericImplement;

public class LivreDAO extends GenericImplement<Livre,Long> {
    public LivreDAO(Class<Livre> entityClass) {
        super(entityClass);
    }
}
