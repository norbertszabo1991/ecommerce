package hu.example.ecommerce.repository;

import hu.example.ecommerce.model.Order;
import jakarta.ejb.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Singleton
public class OrderRepository {
    @PersistenceContext()
    private EntityManager em;


    public void save(Order order) {
        em.persist(order);
    }

    public Order findById(Long id) {
        return em.find(Order.class, id);
    }
}
