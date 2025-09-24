package hu.example.ecommerce.repository;

import hu.example.ecommerce.model.Product;
import jakarta.ejb.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Singleton
public class ProductRepository {
    @PersistenceContext()
    private EntityManager em;

    public void save(Product product) {
        em.persist(product);
    }

    public Product findById(Long id) {
        return em.find(Product.class, id);
    }

    public List<Product> findAll() {
        return em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    public Product update(Product product){
        return em.merge(product);
    }
    public void delete(Product product){
        em.remove(product);
    }
}
