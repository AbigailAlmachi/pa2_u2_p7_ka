
package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@Entity
@Table(name = "mascotas")
@NamedQueries({
        @NamedQuery(name = "Mascota.buscarPorNumero", query = "SELECT m FROM Mascota m WHERE m.id = :numero"),
        @NamedQuery(name = "Mascota.buscarPorNombre", query = "SELECT m FROM Mascota m WHERE m.nombre = :nombre")
})
public class Mascota {

    @Id
    @Column(name = "mass_id")
    private String id;

    @Column(name = "mass_nombre")
    private String nombre;

    @Column(name = "mass_raza")
    private String raza;

    @Column(name = "mass_edad")
    private int edad;

    @Column(name = "mass_color")
    private String color;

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

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Mascota [id=" + id
                + ", nombre=" + nombre
                + ", raza=" + raza
                + ", edad=" + edad
                + ", color=" + color + "]";
    }
}
