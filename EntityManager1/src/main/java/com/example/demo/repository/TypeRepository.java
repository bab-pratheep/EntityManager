package com.example.demo.repository;

import com.example.demo.model.Type;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TypeRepository {

    @Autowired
    private EntityManager entityManager;

    public List<Type> getAllTypes() {
        TypedQuery<Type> query = entityManager.createQuery("SELECT t FROM Type t", Type.class);
        return query.getResultList();
    }

    public void saveType(Type type) {
        entityManager.persist(type);
    }

    public Type findById(int id) {
        return entityManager.find(Type.class, id);
    }
}
