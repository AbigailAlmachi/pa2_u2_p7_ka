package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Tratamiento;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.TratamientoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class TratamientoRepositoryImpl implements TratamientoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Tratamiento tratamiento) {
        this.entityManager.persist(tratamiento);
    }

    @Override
    public Optional<Tratamiento> read(String id) {
        Tratamiento tratamiento = this.entityManager.find(Tratamiento.class, id);
        return Optional.ofNullable(tratamiento);
    }

    @Override
    public Optional<Tratamiento> readByNombre(String nombre) {
        TypedQuery<Tratamiento> query = this.entityManager.createQuery(
            "SELECT t FROM Tratamiento t WHERE t.nombre = :nombre",
            Tratamiento.class
        );

        query.setParameter("nombre", nombre);

        List<Tratamiento> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Tratamiento> readAll() {
        TypedQuery<Tratamiento> query = this.entityManager.createQuery(
            "SELECT t FROM Tratamiento t", Tratamiento.class
        );

        return query.getResultList();
    }

    @Override
    public Optional<Tratamiento> readByNombreNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM tratamientos t WHERE t.trat_nombre = :nombre",
            Tratamiento.class
        );

        query.setParameter("nombre", nombre);

        List<Tratamiento> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of((Tratamiento) resultados.get(0));
    }

    @Override
    public List<Tratamiento> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
            "SELECT * FROM tratamientos", Tratamiento.class
        );

        return query.getResultList();
    }

    @Override
    public void update(Tratamiento tratamiento) {
        this.entityManager.merge(tratamiento);
    }

    @Override
    public void delete(String id) {
        Optional<Tratamiento> tratamiento = this.read(id);
        tratamiento.ifPresent(this.entityManager::remove);
    }
}