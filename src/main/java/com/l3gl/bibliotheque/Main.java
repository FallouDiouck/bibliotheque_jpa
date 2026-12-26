package com.l3gl.bibliotheque;

import com.l3gl.bibliotheque.config.JPAConfig;
import jakarta.persistence.EntityManager;

public class Main {
    static void main() {
        EntityManager em = JPAConfig.getEntityManager();
    }
}
