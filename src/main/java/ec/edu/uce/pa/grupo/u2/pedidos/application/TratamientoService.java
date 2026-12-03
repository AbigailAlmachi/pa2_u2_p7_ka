package ec.edu.uce.pa.grupo.u2.pedidos.application;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Tratamiento;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.TratamientoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class TratamientoService {

    @Inject 
    private TratamientoRepository tratamientoRepository;

    public void guardar(Tratamiento tratamiento){
        this.tratamientoRepository.create(tratamiento);
    }

    public Tratamiento buscarPorId(Long id){
        return this.tratamientoRepository.read(id);
    }

    public void actualizar(Tratamiento tratamiento){
        this.tratamientoRepository.update(tratamiento);
    }

    public void eliminar(Long id){
        this.tratamientoRepository.delete(id);
    }

}
