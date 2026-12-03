package ec.edu.uce.pa.grupo.u2.pedidos.application;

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

    public void guardar(Libro libro){
        this.libroRepository.create(libro);
    }

    public Libro buscarPorId(Long id){
        return this.libroRepository.read(id);
    }

    public void actualizar(Libro libro){
        this.libroRepository.update(libro);
    }

    public void eliminar(Long id){
        this.libroRepository.delete(id);
    }

}
