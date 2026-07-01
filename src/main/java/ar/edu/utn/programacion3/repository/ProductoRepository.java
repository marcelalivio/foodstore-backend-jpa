package ar.edu.utn.programacion3.repository;

import ar.edu.utn.programacion3.entities.Producto;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ProductoRepository extends BaseRepository<Producto> {

    public ProductoRepository() {
        super(Producto.class);
    }

    // Consulta JPQL que busca todos los productos cuya categoría
    // coincide con el ID recibido por parámetro y que además no estén eliminados.
    public List<Producto> buscarPorCategoria(Long categoriaId) {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                            "SELECT p FROM Producto p " +
                                    "WHERE p.categoria.id = :categoriaId " +
                                    "AND p.eliminado = false",
                            Producto.class
                    )
                    .setParameter("categoriaId", categoriaId)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    // Devuelve todos los productos disponibles y no eliminados.
    public List<Producto> buscarDisponibles() {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                    "FROM Producto p " +
                            "WHERE p.disponible = true " +
                            "AND p.eliminado = false",
                    Producto.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    // Devuelve los productos cuyo stock es menor al valor recibido.
    public List<Producto> buscarPorStockMenor(Integer stock) {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                            "FROM Producto p " +
                                    "WHERE p.stock < :stock " +
                                    "AND p.eliminado = false",
                            Producto.class
                    )
                    .setParameter("stock", stock)
                    .getResultList();

        } finally {
            em.close();
        }
    }
}