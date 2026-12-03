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
        this.tratamientoRepository.create(tratamiento);
    }

    public Optional<Tratamiento> buscarPorId(String id) {
        return this.tratamientoRepository.read(id);
    }

    public Optional<Tratamiento> buscarPorNumero(String numero) {
        return this.tratamientoRepository.readByNumber(numero);
    }

    public List<Tratamiento> buscarTodos() {
        return this.tratamientoRepository.readAll();
    }

    public Optional<Tratamiento> buscarPorNumeroNativo(String numero) {
        return this.tratamientoRepository.readByNumberNative(numero);
    }

    public List<Tratamiento> buscarTodosNativo() {
        return this.tratamientoRepository.readAllNative();
    }

    public void actualizar(Tratamiento tratamiento) {
        this.tratamientoRepository.update(tratamiento);
    }

    public void eliminar(String id) {
        this.tratamientoRepository.delete(id);
    }
}