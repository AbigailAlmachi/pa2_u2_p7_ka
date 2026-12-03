package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Materia;

public interface MateriaRepository {

    public void create(Materia materia);

    public Materia read(Long id);

    public void update(Materia materia);

    public void delete(Long id);
}
