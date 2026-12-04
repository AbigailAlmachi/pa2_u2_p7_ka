package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Autor;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.AutorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class AutorRepositoryImpl implements AutorRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Autor autor) {
        this.entityManager.persist(autor);
    }

    @Override
    public Optional<Autor> read(String id) {
        Autor autor = this.entityManager.find(Autor.class, id);
        return Optional.ofNullable(autor);
    }

    @Override
    public Optional<Autor> readByNombre(String nombre) {
        TypedQuery<Autor> query = this.entityManager.createQuery(
            "SELECT a FROM Autor a WHERE a.nombre = :nombre",
            Autor.class
        );

        query.setParameter("nombre", nombre);

        List<Autor> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Autor> readAll() {
        TypedQuery<Autor> query = this.entityManager.createQuery(
            "SELECT a FROM Autor a", Autor.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Autor> readByNombreNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM autores a WHERE a.autt_nombre = :nombre",
            Autor.class
        );

        query.setParameter("nombre", nombre);

        List<Autor> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of((Autor) resultados.get(0));
    }

    @Override
    public List<Autor> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM autores", Autor.class
        );

        return query.getResultList();
    }

    @Override
    public void update(Autor autor) {
        this.entityManager.merge(autor);
    }

    @Override
    public void delete(String id) {
        Optional<Autor> autor = this.read(id);
        autor.ifPresent(this.entityManager::remove);
    }
}