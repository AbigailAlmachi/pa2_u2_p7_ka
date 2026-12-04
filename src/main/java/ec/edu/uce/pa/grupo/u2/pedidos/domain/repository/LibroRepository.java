
package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;

public interface LibroRepository {

    void create(Libro libro);

    Optional<Libro> read(String id);

    Optional<Libro> readByNumber(String numero);

    List<Libro> readAll();

    Optional<Libro> readByNumberNative(String numero);

    List<Libro> readAllNative();

    void update(Libro libro);

    void delete(String id);
}
