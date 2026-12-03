package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;

public interface LibroRepository {

    public void create(Libro libro);

    public Libro read(Long id);

    public void update(Libro libro);

    public void delete(Long id);
}
