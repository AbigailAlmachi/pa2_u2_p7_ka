package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MascotaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class MascotaRepositoryImpl implements MascotaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Mascota mascota) {
        this.entityManager.persist(mascota);
    }

    @Override
    public Optional<Mascota> read(String id) {
        Mascota mascota = this.entityManager.find(Mascota.class, id);
        return Optional.ofNullable(mascota);
    }

    @Override
    public Optional<Mascota> readByNumber(String id) {
        Mascota mascota = this.entityManager.find(Mascota.class, id);
        return Optional.ofNullable(mascota);
    }

    @Override
    public List<Mascota> readAll() {
        TypedQuery<Mascota> query = this.entityManager.createQuery(
                "SELECT P FROM Mascota p",
                Mascota.class);

        return query.getResultList();
    }

    @Override
    public void update(Mascota mascota) {
        this.entityManager.merge(mascota);
    }

    @Override
    public void delete(String id) {
        Optional<Mascota> query = this.read(id);
        query.ifPresent(this.entityManager::remove);
    }
}
