package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;

public interface MascotaRepository {

    public void create(Mascota mascota);

    public Optional<Mascota> read(String id);

    public Optional<Mascota> readByNumber(String numero);

    public List<Mascota> readAll();

    public Optional<Mascota> readByNumberNative(String numero);

    public List<Mascota> readAllNative();

    public void update(Mascota mascota);

    public void delete(String id);
}