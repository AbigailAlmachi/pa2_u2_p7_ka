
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
        libroRepository.create(libro);
    }

    public Optional<Libro> buscarPorId(String id) {
        return libroRepository.read(id);
    }

    public Optional<Libro> buscarPorNumero(String titulo) {
        return libroRepository.readByTitulo(titulo);
    }

    public Optional<Libro> buscarPorNumeroNativo(String titulo) {
        return libroRepository.readByTituloNative(titulo);
    }

    public List<Libro> buscarTodos() {
        return libroRepository.readAll();
    }

    public List<Libro> buscarTodosNativo() {
        return libroRepository.readAllNative();
    }

    public void actualizar(Libro libro) {
        libroRepository.update(libro);
    }

    public void eliminar(String id) {
        libroRepository.delete(id);
    }
}
