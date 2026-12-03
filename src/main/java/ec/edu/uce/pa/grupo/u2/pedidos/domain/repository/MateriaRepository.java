package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Materia;

public interface MateriaRepository {

    public void create(Materia materia);

    public Optional<Materia> read(String id);

    public Optional<Materia> readByNumber(String numero);

    public List<Materia> readAll();

    public Optional<Materia> readByNumberNative(String numero);

    public List<Materia> readAllNative();

    public void update(Materia materia);

    public void delete(String id);
}