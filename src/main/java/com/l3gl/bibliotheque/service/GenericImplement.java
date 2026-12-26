package com.l3gl.bibliotheque.service;
import com.l3gl.bibliotheque.config.JPAConfig;

import jakarta.persistence.EntityManager;

import java.util.List;

public class GenericImplement<T,ID> implements GenericDAO<T,ID> {
    Class<T> entityClass;

    public GenericImplement(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public void save(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        }catch (Exception e){
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
        }finally {
            em.close();
        }

    }

    @Override
    public void update(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        }catch (Exception e){
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
        }finally {
            em.close();
        }

    }

    @Override
    public void delete(T entity) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.remove(entity);
            em.getTransaction().commit();
        }catch (Exception e){
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
        }finally {
            em.close();
        }

    }

    @Override
    public T findById(Long id) {
        EntityManager em = JPAConfig.getEntityManager();
        return em.find(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        String jpql = "select t from "+entityClass.getSimpleName()+" t ";
        return em.createQuery(jpql,entityClass).getResultList();
    }
}
