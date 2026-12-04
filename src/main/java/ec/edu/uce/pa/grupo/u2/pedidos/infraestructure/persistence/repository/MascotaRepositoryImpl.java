
package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MascotaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class MascotaRepositoryImpl implements MascotaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Mascota mascota) {
        entityManager.persist(mascota);
    }

    @Override
    public Optional<Mascota> read(String id) {
        return Optional.ofNullable(
                entityManager.find(Mascota.class, id));
    }

    @Override
    public Optional<Mascota> readByNumber(String numero) {
        TypedQuery<Mascota> query = entityManager.createQuery(
                "SELECT m FROM Mascota m WHERE m.id = :numeroVariable",
                Mascota.class);

        query.setParameter("numeroVariable", numero);

        List<Mascota> resultados = query.getResultList();

        return resultados.isEmpty()
                ? Optional.empty()
                : Optional.of(resultados.get(0));
    }

    @Override
    public List<Mascota> readAll() {
        return entityManager.createQuery(
                "SELECT m FROM Mascota m",
                Mascota.class).getResultList();
    }

    @Override
    public Optional<Mascota> readByNumberNative(String numero) {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM mascotas m WHERE m.mass_id = :numero",
                Mascota.class);

        query.setParameter("numero", numero);

        List<Mascota> resultados = query.getResultList();

        return resultados.isEmpty()
                ? Optional.empty()
                : Optional.of(resultados.get(0));
    }

    @Override
    public List<Mascota> readAllNative() {
        Query query = entityManager.createNativeQuery(
                "SELECT * FROM mascotas",
                Mascota.class);

        return query.getResultList();
    }

    @Override
    public Optional<Mascota> readByNombreNamed(String nombre) {
        TypedQuery<Mascota> query = entityManager.createNamedQuery(
                "Mascota.buscarPorNombre",
                Mascota.class);

        query.setParameter("nombre", nombre);

        List<Mascota> resultados = query.getResultList();

        return resultados.isEmpty()
                ? Optional.empty()
                : Optional.of(resultados.get(0));
    }

    @Override
    public void update(Mascota mascota) {
        entityManager.merge(mascota);
    }

    @Override
    public void delete(String id) {
        read(id).ifPresent(entityManager::remove);
    }
}
