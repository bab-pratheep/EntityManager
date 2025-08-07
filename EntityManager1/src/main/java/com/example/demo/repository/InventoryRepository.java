package com.example.demo.repository;

import com.example.demo.model.Inventory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InventoryRepository {

    @Autowired
    private EntityManager entityManager;

    public List<Inventory> getAllInventories() {
        String jpql = "SELECT i FROM Inventory i";
        TypedQuery<Inventory> query = entityManager.createQuery(jpql, Inventory.class);
        return query.getResultList();
    }

 
}
