package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Materia;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaService {

    @Inject
    private MateriaRepository materiaRepository;

    public void guardar(Materia materia) {
        this.materiaRepository.create(materia);
    }

    public Optional<Materia> buscarPorId(String id) {
        return this.materiaRepository.read(id);
    }

    public Optional<Materia> buscarPorNumero(String numero) {
        return this.materiaRepository.readByNumber(numero);
    }

    public List<Materia> buscarTodos() {
        return this.materiaRepository.readAll();
    }

    public Optional<Materia> buscarPorNumeroNativo(String numero) {
        return this.materiaRepository.readByNumberNative(numero);
    }

    public List<Materia> buscarTodosNativo() {
        return this.materiaRepository.readAllNative();
    }

    public void actualizar(Materia materia) {
        this.materiaRepository.update(materia);
    }

    public void eliminar(String id) {
        this.materiaRepository.delete(id);
    }
}