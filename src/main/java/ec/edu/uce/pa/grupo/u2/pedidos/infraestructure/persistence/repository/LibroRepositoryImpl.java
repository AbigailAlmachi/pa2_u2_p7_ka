package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.LibroRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
public Optional<Libro> readByNumber(String id) {
    Libro libro = this.entityManager.find(Libro.class, id);
    return Optional.ofNullable(libro);
}

    @Override
    public List<Libro> readAll() {
        TypedQuery<Libro> query = this.entityManager.createQuery(
            "SELECT P FROM Libro p",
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
        Optional<Libro> query = this.read(id);
        query.ifPresent(this.entityManager::remove);
    }

}
