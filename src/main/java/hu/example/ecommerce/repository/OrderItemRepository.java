package hu.example.ecommerce.repository;

import hu.example.ecommerce.model.Order;
import jakarta.ejb.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Singleton
public class OrderItemRepository {

    @PersistenceContext()
    private EntityManager em;


    public void save(Order order) {
        em.persist(order);
    }
}
