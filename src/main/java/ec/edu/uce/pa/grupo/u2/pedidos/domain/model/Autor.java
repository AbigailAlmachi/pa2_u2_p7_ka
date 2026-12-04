
package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@Entity
@Table(name = "autores")
@NamedQueries({
        @NamedQuery(name = "Autor.buscarPorNumero", query = "SELECT a FROM Autor a WHERE a.id = :numero"),
        @NamedQuery(name = "Autor.buscarPorNombre", query = "SELECT a FROM Autor a WHERE a.nombre = :nombre")
})
public class Autor {

    @Id
    @Column(name = "autt_id")
    private String id;

    @Column(name = "autt_nombre")
    private String nombre;

    @Column(name = "autt_nacionalidad")
    private String nacionalidad;

    @Column(name = "autt_fechaNacimiento")
    private String fechaNacimiento;

    @Column(name = "autt_fechaFallecimiento")
    private String fechaFallecimiento;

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

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getFechaFallecimiento() {
        return fechaFallecimiento;
    }

    public void setFechaFallecimiento(String fechaFallecimiento) {
        this.fechaFallecimiento = fechaFallecimiento;
    }

    @Override
    public String toString() {
        return "Autor [id=" + id
                + ", nombre=" + nombre
                + ", nacionalidad=" + nacionalidad
                + ", fechaNacimiento=" + fechaNacimiento
                + ", fechaFallecimiento=" + fechaFallecimiento + "]";
    }
}
