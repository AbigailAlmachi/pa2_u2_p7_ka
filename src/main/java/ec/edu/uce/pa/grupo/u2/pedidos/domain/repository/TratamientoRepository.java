package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Tratamiento;

public interface TratamientoRepository {

    public void create(Tratamiento tratamiento);

    public Optional<Tratamiento> read(String id);

    public Optional<Tratamiento> readByNumber(String numero);

    public List<Tratamiento> readAll();

    public Optional<Tratamiento> readByNumberNative(String numero);

    public List<Tratamiento> readAllNative();

    public void update(Tratamiento tratamiento);

    public void delete(String id);
}