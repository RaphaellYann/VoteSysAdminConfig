package com.votesys.votesysadminconfig.model.DAO;

import com.votesys.votesysadminconfig.model.Admin;
import jakarta.persistence.EntityManager;

public class AdminDAO {

    private final EntityManager entityManager;

    public AdminDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void salvar(Admin admin) {
        entityManager.getTransaction().begin();
        entityManager.persist(admin);
        entityManager.getTransaction().commit();
    }
}