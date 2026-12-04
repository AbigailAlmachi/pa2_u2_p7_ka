
package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Tratamiento;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.TratamientoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TratamientoService {

    @Inject
    private TratamientoRepository tratamientoRepository;

    public void guardar(Tratamiento tratamiento) {
        tratamientoRepository.create(tratamiento);
    }

    public Optional<Tratamiento> buscarPorId(String id) {
        return tratamientoRepository.read(id);
    }

    public Optional<Tratamiento> buscarPorNumero(String nombre) {
        return tratamientoRepository.readByNombre(nombre);
    }

    public Optional<Tratamiento> buscarPorNumeroNativo(String nombre) {
        return tratamientoRepository.readByNombreNative(nombre);
    }

    public List<Tratamiento> buscarTodos() {
        return tratamientoRepository.readAll();
    }

    public List<Tratamiento> buscarTodosNativo() {
        return tratamientoRepository.readAllNative();
    }

    public void actualizar(Tratamiento tratamiento) {
        tratamientoRepository.update(tratamiento);
    }

    public void eliminar(String id) {
        tratamientoRepository.delete(id);
    }
}
