package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;

public interface MascotaRepository {

    public void create(Mascota mascota);

    public Mascota read(Long id);

    public void update(Mascota mascota);

    public void delete(Long id);

}
