package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Autor;

public interface AutorRepository {

    public void create(Autor autor);

    public Optional<Autor> read(String id);

    public Optional<Autor> readyByNumber(String numero);

    public List<Autor> readAll();

    public Optional<Autor> readByNumberNative(String numero);

    public List<Autor> readAllNative();

    public void update(Autor autor);

    public void delete(String id);
}