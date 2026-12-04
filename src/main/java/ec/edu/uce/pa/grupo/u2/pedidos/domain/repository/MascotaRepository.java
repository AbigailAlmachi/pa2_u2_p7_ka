
package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;

public interface MascotaRepository {

    void create(Mascota mascota);

    Optional<Mascota> read(String id);

    Optional<Mascota> readByNumber(String numero);

    List<Mascota> readAll();

    Optional<Mascota> readByNumberNative(String numero);

    List<Mascota> readAllNative();

    Optional<Mascota> readByNombreNamed(String nombre);

    void update(Mascota mascota);

    void delete(String id);
}
