package ar.edu.utn.programacion3.repository;

import ar.edu.utn.programacion3.entities.Usuario;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class UsuarioRepository extends BaseRepository<Usuario> {

    public UsuarioRepository() {
        super(Usuario.class);
    }

    // Busca un usuario por su dirección de correo electrónico.
    public Optional<Usuario> buscarPorMail(String mail) {

        EntityManager em = emf.createEntityManager();

        try {

            List<Usuario> usuarios = em.createQuery(
                            "FROM Usuario u WHERE u.mail = :mail AND u.eliminado = false",
                            Usuario.class
                    )
                    .setParameter("mail", mail)
                    .getResultList();

            if (usuarios.isEmpty()) {
                return Optional.empty();
            }

            return Optional.of(usuarios.get(0));

        } finally {
            em.close();
        }
    }
}