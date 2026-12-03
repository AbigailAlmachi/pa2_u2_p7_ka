package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Tratamiento;

public interface TratamientoRepository {

    public void create(Tratamiento tratamiento);

    public Tratamiento read(Long id);

    public void update(Tratamiento tratamiento);

    public void delete(Long id);
}
