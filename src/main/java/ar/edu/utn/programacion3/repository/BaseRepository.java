package ar.edu.utn.programacion3.repository;

import ar.edu.utn.programacion3.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepository<T> {

    protected Class<T> clazz;
    protected EntityManagerFactory emf;

    public BaseRepository(Class<T> clazz) {
        this.clazz = clazz;
        this.emf = JPAUtil.getEntityManagerFactory();
    }

    public T guardar(T entity) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();

            T entityGuardada = em.merge(entity);

            em.getTransaction().commit();

            return entityGuardada;

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public Optional<T> buscarPorId(Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            T entity = em.find(clazz, id);

            return Optional.ofNullable(entity);

        } finally {
            em.close();
        }
    }

    public List<T> listarActivos() {

        EntityManager em = emf.createEntityManager();

        try {

            return em.createQuery(
                    "FROM " + clazz.getSimpleName() + " e WHERE e.eliminado = false",
                    clazz
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public boolean eliminarLogico(Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            T entity = em.find(clazz, id);

            if (entity == null) {
                return false;
            }

            em.getTransaction().begin();

            Field field = entity.getClass().getSuperclass()
                    .getDeclaredField("eliminado");

            field.setAccessible(true);
            field.set(entity, true);

            em.merge(entity);

            em.getTransaction().commit();

            return true;

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw new RuntimeException(e);

        } finally {
            em.close();
        }
    }
}
