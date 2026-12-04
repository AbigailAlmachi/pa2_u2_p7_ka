
package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@Entity
@Table(name = "tratamientos")
@NamedQueries({
        @NamedQuery(name = "Tratamiento.buscarPorNumero", query = "SELECT t FROM Tratamiento t WHERE t.id = :numero"),
        @NamedQuery(name = "Tratamiento.buscarPorNombre", query = "SELECT t FROM Tratamiento t WHERE t.nombre = :nombre")
})
public class Tratamiento {

    @Id
    @Column(name = "trat_id")
    private String id;

    @Column(name = "trat_nombre")
    private String nombre;

    @Column(name = "trat_descripcion")
    private String descripcion;

    @Column(name = "trat_valor")
    private double valor;

    @Column(name = "trat_duracion")
    private String duracion;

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "Tratamiento [id=" + id
                + ", nombre=" + nombre
                + ", descripcion=" + descripcion
                + ", valor=" + valor
                + ", duracion=" + duracion + "]";
    }
}
