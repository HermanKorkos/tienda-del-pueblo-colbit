package es.colbit.pcbox.repositorio;

import java.util.List;
import java.util.Map;

import es.colbit.pcbox.modelo.Producto;
import es.colbit.pcbox.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;

/** Guarda y lee productos con JPA. Aqui no hay SQL, solo JPQL y EntityManager. */
public class ProductoRepositorio {

    /** CREATE. */
    public void guardar(Producto producto) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            try {
                em.persist(producto);
                em.getTransaction().commit();
            } catch (RuntimeException e) {
                deshacer(em);
                throw e;
            }
        }
    }

    /** READ de todos. */
    public List<Producto> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT p FROM Producto p JOIN FETCH p.categoria ORDER BY p.id", Producto.class)
                    .getResultList();
        }
    }

    /** READ de uno. Devuelve null si no existe. */
    public Producto buscarPorId(int id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Producto.class, id);
        }
    }

    /** Devuelve el producto de esa referencia o null si no existe. */
    public Producto buscarPorReferencia(String referencia) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            List<Producto> lista = em.createQuery(
                    "SELECT p FROM Producto p JOIN FETCH p.categoria WHERE p.referencia = :referencia", Producto.class)
                    .setParameter("referencia", referencia)
                    .getResultList();
            return lista.isEmpty() ? null : lista.get(0);
        }
    }

    /** Productos que tienen ese texto en el nombre. */
    public List<Producto> buscarPorNombre(String texto) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery(
                    "SELECT p FROM Producto p JOIN FETCH p.categoria WHERE p.nombre LIKE :texto", Producto.class)
                    .setParameter("texto", "%" + texto + "%")
                    .getResultList();
        }
    }

    /** UPDATE. */
    public void actualizar(Producto producto) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            try {
                em.merge(producto);
                em.getTransaction().commit();
            } catch (RuntimeException e) {
                deshacer(em);
                throw e;
            }
        }
    }

    /** DELETE. Devuelve false si no existe. */
    public boolean eliminar(int id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            try {
                Producto producto = em.find(Producto.class, id);
                if (producto != null) {
                    em.remove(producto);
                }
                em.getTransaction().commit();
                return producto != null;
            } catch (RuntimeException e) {
                deshacer(em);
                throw e;
            }
        }
    }

    /** COUNT. */
    public long contar() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT COUNT(p) FROM Producto p", Long.class).getSingleResult();
        }
    }

    /**
     * Compra varios productos a la vez. O se restan todos o no se resta ninguno.
     * El mapa tiene el id de cada producto y la cantidad.
     */
    public void comprar(Map<Integer, Integer> carrito) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            try {
                for (Integer id : carrito.keySet()) {
                    Producto producto = em.find(Producto.class, id, LockModeType.PESSIMISTIC_WRITE);
                    if (producto == null) {
                        throw new IllegalArgumentException("No existe el producto " + id);
                    }
                    producto.restarStock(carrito.get(id));
                    em.flush();
                }
                em.getTransaction().commit();
            } catch (RuntimeException e) {
                deshacer(em);
                throw e;
            }
        }
    }

    private void deshacer(EntityManager em) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
    }
}
