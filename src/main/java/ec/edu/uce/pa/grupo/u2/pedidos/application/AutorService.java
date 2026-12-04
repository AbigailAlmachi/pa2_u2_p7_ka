
package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Autor;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.AutorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AutorService {

    @Inject
    private AutorRepository autorRepository;

    public void guardar(Autor autor) {
        autorRepository.create(autor);
    }

    public Optional<Autor> buscarPorId(String id) {
        return autorRepository.read(id);
    }

    public Optional<Autor> buscarPorNumero(String nombre) {
        return autorRepository.readByNombre(nombre);
    }

    public Optional<Autor> buscarPorNumeroNativo(String nombre) {
        return autorRepository.readByNombreNative(nombre);
    }

    public List<Autor> buscarTodos() {
        return autorRepository.readAll();
    }

    public List<Autor> buscarTodosNativo() {
        return autorRepository.readAllNative();
    }

    public void actualizar(Autor autor) {
        autorRepository.update(autor);
    }

    public void eliminar(String id) {
        autorRepository.delete(id);
    }
}
