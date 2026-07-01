package ar.edu.utn.programacion3.repository;

import ar.edu.utn.programacion3.entities.Pedido;
import ar.edu.utn.programacion3.enums.Estado;
import jakarta.persistence.EntityManager;

import java.util.List;

public class PedidoRepository extends BaseRepository<Pedido> {

    public PedidoRepository() {
        super(Pedido.class);
    }

    // Busca todos los pedidos realizados por un usuario.
    public List<Pedido> buscarPorUsuario(Long usuarioId) {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                            "FROM Pedido p WHERE p.usuario.id = :usuarioId AND p.eliminado = false",
                            Pedido.class
                    )
                    .setParameter("usuarioId", usuarioId)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    // Busca pedidos según su estado.
    public List<Pedido> buscarPorEstado(Estado estado) {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                            "FROM Pedido p WHERE p.estado = :estado AND p.eliminado = false",
                            Pedido.class
                    )
                    .setParameter("estado", estado)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    // Devuelve todos los pedidos ordenados por fecha.
    public List<Pedido> listarOrdenadosPorFecha() {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                    "FROM Pedido p WHERE p.eliminado = false ORDER BY p.fecha",
                    Pedido.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
}