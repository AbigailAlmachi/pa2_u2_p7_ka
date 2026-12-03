package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.LibroRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class LibroService {

    @Inject 
    private LibroRepository libroRepository;

    public void guardar(Libro libro) {
        this.libroRepository.create(libro);
    }

    public Optional<Libro> buscarPorId(String id) {
        return this.libroRepository.read(id);
    }

    public Optional<Libro> buscarPorNumero(String numero) {
        return this.libroRepository.readByNumber(numero);
    }

    public List<Libro> buscarTodos() {
        return this.libroRepository.readAll();
    }

    public Optional<Libro> buscarPorNumeroNativo(String numero) {
        return this.libroRepository.readByNumberNative(numero);
    }

    public List<Libro> buscarTodosNativo() {
        return this.libroRepository.readAllNative();
    }

    public void actualizar(Libro libro) {
        this.libroRepository.update(libro);
    }

    public void eliminar(String id) {
        this.libroRepository.delete(id);
    }
}