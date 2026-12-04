package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Materia;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MateriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class MateriaRepositoryImpl implements MateriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Materia materia) {
        this.entityManager.persist(materia);
    }

    @Override
    public Optional<Materia> read(String id) {
        Materia materia = this.entityManager.find(Materia.class, id);
        return Optional.ofNullable(materia);
    }

    @Override
    public Optional<Materia> readByNombre(String nombre) {
        TypedQuery<Materia> query = this.entityManager.createQuery(
            "SELECT m FROM Materia m WHERE m.nombre = :nombre",
            Materia.class
        );

        query.setParameter("nombre", nombre);

        List<Materia> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Materia> readAll() {
        TypedQuery<Materia> query = this.entityManager.createQuery(
            "SELECT m FROM Materia m", Materia.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Materia> readByNombreNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM materias m WHERE m.matt_nombre = :nombre",
            Materia.class
        );

        query.setParameter("nombre", nombre);

        List<Materia> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of((Materia) resultados.get(0));
    }

    @Override
    public List<Materia> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM materias", Materia.class
        );

        return query.getResultList();
    }

    @Override
    public void update(Materia materia) {
        this.entityManager.merge(materia);
    }

    @Override
    public void delete(String id) {
        Optional<Materia> materia = this.read(id);
        materia.ifPresent(this.entityManager::remove);
    }
}