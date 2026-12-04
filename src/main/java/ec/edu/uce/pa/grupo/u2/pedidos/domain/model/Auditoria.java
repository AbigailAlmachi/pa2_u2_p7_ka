package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table (name = "auditorias")
@Entity 
public class Auditoria {

    @Id 
    @SequenceGenerator (name = "audi_seq", sequenceName = "audi_seq", allocationSize = 1 )
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "ausi_seq" )
    @Column (name = "audi_id")
    private Integer id; 
    private String nombreMetodo;
    private Long tiempoEjecucion;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }
    public Long getTiempoEjecucion() {
        return tiempoEjecucion;
    }
    public void setTiempoEjecucion(Long tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }

}
