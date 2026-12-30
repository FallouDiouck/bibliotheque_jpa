package com.l3gl.bibliotheque.dao;

import java.util.List;

public interface GenericDAO <T, ID> {
    void save(T entity);
    void update(T entity);
    void delete(T entity);
    T findById(Long id);
    List<T> findAll();
}
