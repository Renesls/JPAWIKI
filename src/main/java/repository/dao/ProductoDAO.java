package repository.dao;

import entities.Producto;
import jakarta.persistence.EntityManager;
import repository.IProducto;

import java.util.List;

public class ProductoDAO implements IProducto {
    
    private final EntityManager em;

    public ProductoDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public Producto guardar(Producto producto) {
        em.getTransaction().begin();
        em.persist(producto);
        em.getTransaction().commit();
        return producto;
    }

    @Override
    public List<Producto> listar() {
        return em.createQuery("FROM Producto", Producto.class).getResultList();
    }

    @Override
    public Producto buscarPorId(Long id) {
        return em.find(Producto.class, id);
    }

    @Override
    public boolean eliminar(Long id) {
        try {
            em.getTransaction().begin();
            Producto producto = em.find(Producto.class, id);
            if (producto != null) {
                em.remove(producto);
                em.getTransaction().commit();
                return true;
            }
            em.getTransaction().rollback();
            return false;
        } catch (Exception e) {
            em.getTransaction().rollback();
            return false;
        }
    }
}
