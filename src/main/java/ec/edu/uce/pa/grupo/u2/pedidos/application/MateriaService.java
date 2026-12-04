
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
        materiaRepository.create(materia);
    }

    public Optional<Materia> buscarPorId(String id) {
        return materiaRepository.read(id);
    }

    public Optional<Materia> buscarPorNumero(String nombre) {
        return materiaRepository.readByNombre(nombre);
    }

    public Optional<Materia> buscarPorNumeroNativo(String nombre) {
        return materiaRepository.readByNombreNative(nombre);
    }

    public List<Materia> buscarTodos() {
        return materiaRepository.readAll();
    }

    public List<Materia> buscarTodosNativo() {
        return materiaRepository.readAllNative();
    }

    public void actualizar(Materia materia) {
        materiaRepository.update(materia);
    }

    public void eliminar(String id) {
        materiaRepository.delete(id);
    }
}
