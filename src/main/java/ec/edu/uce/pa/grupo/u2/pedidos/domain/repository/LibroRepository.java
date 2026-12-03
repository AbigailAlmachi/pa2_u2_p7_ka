package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;

public interface LibroRepository {

    public void create(Libro libro);

    public Optional<Libro> read(String id);

    public Optional<Libro> readByNumber(String numero);

    public List<Libro> readAll();

    public Optional<Libro> readByNumberNative(String numero);

    public List<Libro> readAllNative();

    public void update(Libro libro);

    public void delete(String id);
}