
package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.LibroRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class LibroRepositoryImpl implements LibroRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Libro libro) {
        this.entityManager.persist(libro);
    }

    @Override
    public Optional<Libro> read(String id) {
        Libro libro = this.entityManager.find(Libro.class, id);
        return Optional.ofNullable(libro);
    }

    @Override
    public Optional<Libro> readByNumber(String numero) {
        TypedQuery<Libro> query = this.entityManager.createQuery(
            "SELECT l FROM Libro l WHERE l.id = :numeroVariable",
            Libro.class
        );

        query.setParameter("numeroVariable", numero);

        List<Libro> resultados = query.getResultList();

        return resultados.isEmpty()
            ? Optional.empty()
            : Optional.of(resultados.get(0));
    }

    @Override
    public List<Libro> readAll() {
        TypedQuery<Libro> query = this.entityManager.createQuery(
            "SELECT l FROM Libro l",
            Libro.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Libro> readByNumberNative(String numero) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM libros l WHERE l.libb_id = :numero",
            Libro.class
        );

        query.setParameter("numero", numero);

        List<Libro> resultados = query.getResultList();

        return resultados.isEmpty()
            ? Optional.empty()
            : Optional.of(resultados.get(0));
    }

    @Override
    public List<Libro> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM libros",
            Libro.class
        );

        return query.getResultList();
    }

    @Override
    public void update(Libro libro) {
        this.entityManager.merge(libro);
    }

    @Override
    public void delete(String id) {
        Optional<Libro> libro = this.read(id);
        libro.ifPresent(this.entityManager::remove);
    }
}
