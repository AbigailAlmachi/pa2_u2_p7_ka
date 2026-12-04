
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

        System.out.println("Hello from Quarkus!");

        // ===================== PEDIDO =====================
        System.out.println("-------------------------Pedido------------------------------");

        Optional<Pedido> pedido = pedidoService.buscarPorId("2");
        pedido.ifPresentOrElse(
                p -> System.out.println("Pedido encontrado: " + p),
                () -> System.out.println("Pedido no encontrado"));

        Optional<Pedido> pedidoNumero = pedidoService.buscarPorNumero("PED-001");
        pedidoNumero.ifPresentOrElse(
                p -> System.out.println("Pedido encontrado por numero: " + p),
                () -> System.out.println("Pedido no encontrado por numero"));

        Optional<Pedido> pedidoNativo = pedidoService.buscarPorNumeroNativo("PED-001");
        pedidoNativo.ifPresentOrElse(
                p -> System.out.println("Pedido encontrado por numero nativo: " + p),
                () -> System.out.println("Pedido no encontrado por numero nativo"));

        List<Pedido> pedidosNativos = pedidoService.buscarTodosNativo();
        pedidosNativos.forEach(System.out::println);

        Optional<Pedido> pedidoNamed = pedidoService.buscarPorNumeroNamed("PED-002");
        pedidoNamed.ifPresentOrElse(
                p -> System.out.println("Pedido encontrado por numero Named: " + p),
                () -> System.out.println("Pedido no encontrado por numero Named"));

        Optional<Pedido> pedidoProducto = pedidoService.buscarPorNumeroNamed("Laptop HP");
        pedidoProducto.ifPresentOrElse(
                p -> System.out.println("Pedido encontrado por producto Named: " + p),
                () -> System.out.println("Pedido no encontrado por producto Named"));

        // ===================== AUTOR =====================
        System.out.println("-------------------------Autor------------------------------");

        Optional<Autor> autor = autorService.buscarPorId("2");
        autor.ifPresentOrElse(
                a -> System.out.println("Autor encontrado: " + a),
                () -> System.out.println("Autor no encontrado"));

        Optional<Autor> autorNumero = autorService.buscarPorNumero("2");
        autorNumero.ifPresentOrElse(
                a -> System.out.println("Autor encontrado por id: " + a),
                () -> System.out.println("Autor no encontrado por id"));

        Optional<Autor> autorNativo = autorService.buscarPorNumeroNativo("2");
        autorNativo.ifPresentOrElse(
                a -> System.out.println("Autor encontrado por id nativo: " + a),
                () -> System.out.println("Autor no encontrado por id nativo"));

        List<Autor> autoresNativos = autorService.buscarTodosNativo();
        autoresNativos.forEach(System.out::println);

        // ===================== LIBRO =====================
        System.out.println("-------------------------Libro------------------------------");

        Optional<Libro> libro = libroService.buscarPorId("2");
        libro.ifPresentOrElse(
                l -> System.out.println("Libro encontrado: " + l),
                () -> System.out.println("Libro no encontrado"));

        Optional<Libro> libroNumero = libroService.buscarPorNumero("2");
        libroNumero.ifPresentOrElse(
                l -> System.out.println("Libro encontrado por id: " + l),
                () -> System.out.println("Libro no encontrado por id"));

        Optional<Libro> libroNativo = libroService.buscarPorNumeroNativo("2");
        libroNativo.ifPresentOrElse(
                l -> System.out.println("Libro encontrado por id nativo: " + l),
                () -> System.out.println("Libro no encontrado por id nativo"));

        List<Libro> librosNativos = libroService.buscarTodosNativo();
        librosNativos.forEach(System.out::println);

        // ===================== MASCOTA =====================
        System.out.println("-------------------------Mascota------------------------------");

        Optional<Mascota> mascota = mascotaService.buscarPorId("2");
        mascota.ifPresentOrElse(
                m -> System.out.println("Mascota encontrada: " + m),
                () -> System.out.println("Mascota no encontrada"));

        Optional<Mascota> mascotaNumero = mascotaService.buscarPorNumero("2");
        mascotaNumero.ifPresentOrElse(
                m -> System.out.println("Mascota encontrada por id: " + m),
                () -> System.out.println("Mascota no encontrada por id"));

        Optional<Mascota> mascotaNativa = mascotaService.buscarPorNumeroNativo("2");
        mascotaNativa.ifPresentOrElse(
                m -> System.out.println("Mascota encontrada por id nativo: " + m),
                () -> System.out.println("Mascota no encontrada por id nativo"));

        List<Mascota> mascotasNativas = mascotaService.buscarTodosNativo();
        mascotasNativas.forEach(System.out::println);

        // ===================== MATERIA =====================
        System.out.println("-------------------------Materia------------------------------");

        Optional<Materia> materia = materiaService.buscarPorId("2");
        materia.ifPresentOrElse(
                m -> System.out.println("Materia encontrada: " + m),
                () -> System.out.println("Materia no encontrada"));

        Optional<Materia> materiaNumero = materiaService.buscarPorNumero("2");
        materiaNumero.ifPresentOrElse(
                m -> System.out.println("Materia encontrada por id: " + m),
                () -> System.out.println("Materia no encontrada por id"));

        Optional<Materia> materiaNativa = materiaService.buscarPorNumeroNativo("2");
        materiaNativa.ifPresentOrElse(
                m -> System.out.println("Materia encontrada por id nativo: " + m),
                () -> System.out.println("Materia no encontrada por id nativo"));

        List<Materia> materiasNativas = materiaService.buscarTodosNativo();
        materiasNativas.forEach(System.out::println);

        // ===================== TRATAMIENTO =====================
        System.out.println("-------------------------Tratamiento------------------------------");

        Optional<Tratamiento> tratamiento = tratamientoService.buscarPorId("2");
        tratamiento.ifPresentOrElse(
                t -> System.out.println("Tratamiento encontrado: " + t),
                () -> System.out.println("Tratamiento no encontrado"));

        Optional<Tratamiento> tratamientoNumero = tratamientoService.buscarPorNumero("2");
        tratamientoNumero.ifPresentOrElse(
                t -> System.out.println("Tratamiento encontrado por id: " + t),
                () -> System.out.println("Tratamiento no encontrado por id"));

        Optional<Tratamiento> tratamientoNativo = tratamientoService.buscarPorNumeroNativo("2");
        tratamientoNativo.ifPresentOrElse(
                t -> System.out.println("Tratamiento encontrado por id nativo: " + t),
                () -> System.out.println("Tratamiento no encontrado por id nativo"));

        List<Tratamiento> tratamientosNativos = tratamientoService.buscarTodosNativo();
        tratamientosNativos.forEach(System.out::println);

        return 0;
    }
}
