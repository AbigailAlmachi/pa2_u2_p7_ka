package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Autor;

public interface AutorRepository {

    public void create(Autor autor);    
    
    public Autor read(Long id);

    public void update(Autor autor);

    public void delete(Long id);


}
