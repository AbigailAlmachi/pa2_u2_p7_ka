
package ec.edu.uce.pa.grupo.u2;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.AutorService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.LibroService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.MascotaService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.MateriaService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.TratamientoService;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Autor;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Libro;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Mascota;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Materia;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Tratamiento;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private AutorService autorService;

    @Inject
    private LibroService libroService;

    @Inject
    private MascotaService mascotaService;

    @Inject
    private MateriaService materiaService;

    @Inject
    private TratamientoService tratamientoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("----------------------------------------------------------------------------");

        Optional<Pedido> pedido = pedidoService.buscarPorNumero("PED-001");

        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        System.out.println("\n--- BUSQUEDA NATIVA ---");

        Optional<Pedido> pedidoNativo = pedidoService.buscarPorNumeroNativo("PED-001");

        if (pedidoNativo.isPresent()) {
            System.out.println("Pedido nativo: " + pedidoNativo.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        System.out.println("\n--- TODOS LOS PEDIDOS ---");

        List<Pedido> pedidos = pedidoService.buscarTodosNativo();

        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        System.out.println("-----------------------------------------------------------");

        Optional<Autor> autor = autorService.buscarPorId("AUT-001");

        if (autor.isPresent()) {
            System.out.println("Autor encontrado: " + autor.get());
        } else {
            System.out.println("Autor no encontrado");
        }

        System.out.println("\n--- TODOS LOS AUTORES ---");

        List<Autor> autores = autorService.buscarTodos();

        for (Autor a : autores) {
            System.out.println(a);
        }

        System.out.println(
                "-----------------------------------------------------------------------------------------------");

        Optional<Libro> libro = libroService.buscarPorId("LIB-001");

        if (libro.isPresent()) {
            System.out.println("Libro encontrado: " + libro.get());
        } else {
            System.out.println("Libro no encontrado");
        }

        System.out.println("\n--- TODOS LOS LIBROS ---");

        List<Libro> libros = libroService.buscarTodos();

        for (Libro l : libros) {
            System.out.println(l);
        }

        System.out.println(
                "-----------------------------------------------------------------------------------------------");

        Optional<Mascota> mascota = mascotaService.buscarPorId("MAS-001");

        if (mascota.isPresent()) {
            System.out.println("Mascota encontrada: " + mascota.get());
        } else {
            System.out.println("Mascota no encontrada");
        }

        System.out.println("\n--- TODAS LAS MASCOTAS ---");

        List<Mascota> mascotas = mascotaService.buscarTodos();

        for (Mascota m : mascotas) {
            System.out.println(m);
        }

        System.out.println(
                "-----------------------------------------------------------------------------------------------");

        Optional<Materia> materia = materiaService.buscarPorId("MAT-001");

        if (materia.isPresent()) {
            System.out.println("Materia encontrada: " + materia.get());
        } else {
            System.out.println("Materia no encontrada");
        }

        System.out.println("\n--- TODAS LAS MATERIAS ---");

        List<Materia> materias = materiaService.buscarTodos();

        for (Materia m : materias) {
            System.out.println(m);
        }

        System.out.println(
                "---------------------------------------------------------------------------------------------");

        Optional<Tratamiento> tratamiento = tratamientoService.buscarPorId("TRA-001");

        if (tratamiento.isPresent()) {
            System.out.println("Tratamiento encontrado: " + tratamiento.get());
        } else {
            System.out.println("Tratamiento no encontrado");
        }

        System.out.println("\n--- TODOS LOS TRATAMIENTOS ---");

        List<Tratamiento> tratamientos = tratamientoService.buscarTodos();

        for (Tratamiento t : tratamientos) {
            System.out.println(t);
        }

        return 0;
    }
}
