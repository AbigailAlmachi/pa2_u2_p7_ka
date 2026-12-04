
package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MascotaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MascotaService {

    @Inject
    private MascotaRepository mascotaRepository;

    public void guardar(Mascota mascota) {
        mascotaRepository.create(mascota);
    }

    public Optional<Mascota> buscarPorId(String id) {
        return mascotaRepository.read(id);
    }

    public Optional<Mascota> buscarPorNumero(String nombre) {
        return mascotaRepository.readByNombre(nombre);
    }

    public Optional<Mascota> buscarPorNumeroNativo(String nombre) {
        return mascotaRepository.readByNombreNative(nombre);
    }

    public List<Mascota> buscarTodos() {
        return mascotaRepository.readAll();
    }

    public List<Mascota> buscarTodosNativo() {
        return mascotaRepository.readAllNative();
    }

    public void actualizar(Mascota mascota) {
        mascotaRepository.update(mascota);
    }

    public void eliminar(String id) {
        mascotaRepository.delete(id);
    }
}
