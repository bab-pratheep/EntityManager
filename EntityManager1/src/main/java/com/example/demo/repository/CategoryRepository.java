package com.example.demo.repository;

import com.example.demo.model.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {

    @Autowired
    private EntityManager entityManager;

    public List<Category> getAllCategories() {
        TypedQuery<Category> query = entityManager.createQuery("SELECT c FROM Category c", Category.class);
        return query.getResultList();
    }

    public void saveCategory(Category category) {
        entityManager.persist(category);
    }

    public Category findById(int id) {
        return entityManager.find(Category.class, id);
    }
}
