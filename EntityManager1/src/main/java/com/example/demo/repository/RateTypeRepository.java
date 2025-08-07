package com.example.demo.repository;

import com.example.demo.model.RateType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RateTypeRepository {

    @Autowired
    private EntityManager entityManager;

    public List<RateType> getAllRateTypes() {
        TypedQuery<RateType> query = entityManager.createQuery("SELECT r FROM RateType r", RateType.class);
        return query.getResultList();
    }

    public void saveRateType(RateType rateType) {
        entityManager.persist(rateType);
    }

    public RateType findById(int id) {
        return entityManager.find(RateType.class, id);
    }
}
