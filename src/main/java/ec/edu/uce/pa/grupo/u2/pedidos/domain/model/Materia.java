
package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@Entity
@Table(name = "materias")
@NamedQueries({
        @NamedQuery(name = "Materia.buscarPorNumero", query = "SELECT m FROM Materia m WHERE m.id = :numero"),
        @NamedQuery(name = "Materia.buscarPorNombre", query = "SELECT m FROM Materia m WHERE m.nombre = :nombre")
})
public class Materia {

    @Id
    @Column(name = "matt_id")
    private String id;

    @Column(name = "matt_nombre")
    private String nombre;

    @Column(name = "matt_codigo")
    private String codigo;

    @Column(name = "matt_credito")
    private String credito;

    @Column(name = "matt_carrera")
    private String carrera;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCredito() {
        return credito;
    }

    public void setCredito(String credito) {
        this.credito = credito;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "Materia [id=" + id
                + ", nombre=" + nombre
                + ", codigo=" + codigo
                + ", credito=" + credito
                + ", carrera=" + carrera + "]";
    }
}
