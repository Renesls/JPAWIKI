package repository.dao;

import entities.Categoria;
import jakarta.persistence.EntityManager;
import repository.ICategoria;

import java.util.List;

public class CategoriaDAO implements ICategoria {
    
    private final EntityManager em;

    public CategoriaDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        em.getTransaction().begin();
        em.persist(categoria);
        em.getTransaction().commit();
        return categoria;
    }

    @Override
    public List<Categoria> listar() {
        return em.createQuery("FROM Categoria", Categoria.class).getResultList();
    }

    @Override
    public Categoria buscarPorId(Long id) {
        return em.find(Categoria.class, id);
    }

    @Override
    public boolean eliminar(Long id) {
        try {
            em.getTransaction().begin();
            Categoria categoria = em.find(Categoria.class, id);
            if (categoria != null) {
                em.remove(categoria);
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

