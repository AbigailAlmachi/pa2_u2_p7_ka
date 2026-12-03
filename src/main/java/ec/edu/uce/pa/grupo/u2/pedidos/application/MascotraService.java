package ec.edu.uce.pa.grupo.u2.pedidos.application;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.MascotaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class MascotraService {

    @Inject 
    private MascotaRepository mascotaRepository;

    public void guardar(Mascota mascota){
        this.mascotaRepository.create(mascota);
    }

    public Mascota buscarPorId(Long id){
        return this.mascotaRepository.read(id);
    }

    public void actualizar(Mascota mascota){
        this.mascotaRepository.update(mascota);
    }

    public void eliminar(Long id){
        this.mascotaRepository.delete(id);
    }
    

}
