
package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@Entity
@Table(name = "libros")
@NamedQueries({
        @NamedQuery(name = "Libro.buscarPorNumero", query = "SELECT l FROM Libro l WHERE l.id = :numero"),
        @NamedQuery(name = "Libro.buscarPorTitulo", query = "SELECT l FROM Libro l WHERE l.titulo = :titulo")
})
public class Libro {

    @Id
    @Column(name = "libb_id")
    private String id;

    @Column(name = "libb_titulo")
    private String titulo;

    @Column(name = "libb_autor")
    private String autor;

    @Column(name = "libb_editorial")
    private String editorial;

    @Column(name = "libb_precio")
    private double precio;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Libro [id=" + id
                + ", titulo=" + titulo
                + ", autor=" + autor
                + ", editorial=" + editorial
                + ", precio=" + precio + "]";
    }
}
