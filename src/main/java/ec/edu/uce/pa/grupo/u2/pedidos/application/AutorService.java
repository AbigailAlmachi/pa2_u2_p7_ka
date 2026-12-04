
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
        this.autorRepository.create(autor);
    }

    public Optional<Autor> buscarPorId(String id) {
        return this.autorRepository.read(id);
    }

    public Optional<Autor> buscarPorNumero(String numero) {
        return this.autorRepository.readByNumber(numero);
    }

    public List<Autor> buscarTodos() {
        return this.autorRepository.readAll();
    }

    public Optional<Autor> buscarPorNumeroNativo(String numero) {
        return this.autorRepository.readByNumberNative(numero);
    }

    public List<Autor> buscarTodosNativo() {
        return this.autorRepository.readAllNative();
    }

    public Optional<Autor> buscarPorNombreNamed(String nombre) {
        return this.autorRepository.readByNameNamed(nombre);
    }

    public void actualizar(Autor autor) {
        this.autorRepository.update(autor);
    }

    public void eliminar(String id) {
        this.autorRepository.delete(id);
    }
}
