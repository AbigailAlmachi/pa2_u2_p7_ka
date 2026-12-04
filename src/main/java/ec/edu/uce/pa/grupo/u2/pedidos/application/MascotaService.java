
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
        this.mascotaRepository.create(mascota);
    }

    public Optional<Mascota> buscarPorId(String id) {
        return this.mascotaRepository.read(id);
    }

    public Optional<Mascota> buscarPorNumero(String numero) {
        return this.mascotaRepository.readByNumber(numero);
    }

    public List<Mascota> buscarTodos() {
        return this.mascotaRepository.readAll();
    }

    public Optional<Mascota> buscarPorNumeroNativo(String numero) {
        return this.mascotaRepository.readByNumberNative(numero);
    }

    public List<Mascota> buscarTodosNativo() {
        return this.mascotaRepository.readAllNative();
    }

    public void actualizar(Mascota mascota) {
        this.mascotaRepository.update(mascota);
    }

    public void eliminar(String id) {
        this.mascotaRepository.delete(id);
    }
}
