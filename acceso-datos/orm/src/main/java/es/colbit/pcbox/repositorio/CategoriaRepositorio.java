package es.colbit.pcbox.repositorio;

import java.util.List;

import es.colbit.pcbox.modelo.Categoria;
import es.colbit.pcbox.util.JPAUtil;
import jakarta.persistence.EntityManager;

/** Consultas de categorias. */
public class CategoriaRepositorio {

    /** Devuelve la categoria con su lista de productos ya cargada, o null si no existe. */
    public Categoria buscarPorNombre(String nombre) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            List<Categoria> lista = em.createQuery(
                    "SELECT c FROM Categoria c LEFT JOIN FETCH c.productos WHERE c.nombre = :nombre", Categoria.class)
                    .setParameter("nombre", nombre)
                    .getResultList();
            return lista.isEmpty() ? null : lista.get(0);
        }
    }
}
