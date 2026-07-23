package org.example.jav102su26sd21303.repository;

import jakarta.persistence.EntityManager;
import org.example.jav102su26sd21303.entity.Drink;
import org.example.jav102su26sd21303.utils.EntityManagerUtils;

import java.util.List;

public class DrinkRepository {

    public List<Drink> getAll() {

        try (EntityManager em = EntityManagerUtils.getEntityManager()) {

            return em.createQuery("SELECT d FROM Drink d", Drink.class).getResultList();
        }
    }
}
