package com.example.demo.repository;

import com.example.demo.model.Supplier;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SupplierRepository {

    @Autowired
    private EntityManager entityManager;

    public List<Supplier> getAllSuppliers() {
        TypedQuery<Supplier> query = entityManager.createQuery("SELECT s FROM Supplier s", Supplier.class);
        return query.getResultList();
    }

    public void saveSupplier(Supplier supplier) {
        entityManager.persist(supplier);
    }

    public Supplier findById(int id) {
        return entityManager.find(Supplier.class, id);
    }
}
