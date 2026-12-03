package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Materia;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
    public Optional<Materia> readByNumber(String id) {
        Materia materia = this.entityManager.find(Materia.class, id);
        return Optional.ofNullable(materia);
    }

    @Override
    public List<Materia> readAll() {
        TypedQuery<Materia> query = this.entityManager.createQuery(
                "SELECT p FROM Materia p",
                Materia.class);

        return query.getResultList();
    }

    @Override
    public void update(Materia materia) {
        this.entityManager.merge(materia);
    }

    @Override
    public void delete(String id) {
        Optional<Materia> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }
}
