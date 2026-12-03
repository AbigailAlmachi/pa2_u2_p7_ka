package ec.edu.uce.pa.grupo.u2;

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

        System.out.println("-------------------------Pedido------------------------------");

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorId("2");

        if (pedido2.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido2.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("PED-001");

        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado por numero: " + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        System.out.println("-------------------------Autor------------------------------");

        Optional<Autor> autor = this.autorService.buscarPorId("2");

        if (autor.isPresent()) {
            System.out.println("Autor encontrado: " + autor.get());
        } else {
            System.out.println("Autor no encontrado");
        }

        Optional<Autor> pedidoByNumber1 = this.autorService.buscarPorNumero("PED-002");

        if (pedidoByNumber1.isPresent()) {
            System.out.println("Autor encontrado pos numero: " + pedidoByNumber1.get());
        } else {
            System.out.println("Autor no encontrado por numero");
        }

        System.out.println("-------------------------Libro------------------------------");

        Optional<Libro> libro = this.libroService.buscarPorId("2");

        if (libro.isPresent()) {
            System.out.println("Libro encontrado: " + libro.get());
        } else {
            System.out.println("Libro no encontrado");
        }

        Optional<Libro> libroByNumber = this.libroService.buscarPorId("2");

        if (libroByNumber.isPresent()) {
            System.out.println("Libro encontrado por id: " + libroByNumber.get());
        } else {
            System.out.println("Libro no encontrado por numero");
        }

        System.out.println("-------------------------Mascota------------------------------");

        Optional<Mascota> mascota = this.mascotaService.buscarPorId("2");

        if (mascota.isPresent()) {
            System.out.println("Mascota encontrada: " + mascota.get());
        } else {
            System.out.println("Mascota no encontrada");
        }

        Optional<Mascota> mascotaById = this.mascotaService.buscarPorId("2");

        if (mascotaById.isPresent()) {
            System.out.println("Mascota encontrada por id: " + mascotaById.get());
        } else {
            System.out.println("Mascota no encontrada por id");
        }

        System.out.println("-------------------------Materia------------------------------");
        
        Optional<Materia> materia = this.materiaService.buscarPorId("2");

        if (materia.isPresent()) {
            System.out.println("Materia encontrada: " + materia.get());
        } else {
            System.out.println("Materia no encontrada");
        }

        Optional<Materia> materiaById = this.materiaService.buscarPorId("2");

        if (materiaById.isPresent()) {
            System.out.println("Materia encontrada por id: " + materiaById.get());
        } else {
            System.out.println("Materia no encontrada por id");
        }

        System.out.println("-------------------------Tratamiento------------------------------");

        Optional<Tratamiento> tratamiento = this.tratamientoService.buscarPorId("2");

        if (tratamiento.isPresent()) {
            System.out.println("Tratamiento encontrado: " + tratamiento.get());
        } else {
            System.out.println("Tratamiento no encontrado");
        }

        Optional<Tratamiento> tratamientoById = this.tratamientoService.buscarPorId("2");

        if (tratamientoById.isPresent()) {
            System.out.println("Tratamiento encontrado por id: " + tratamientoById.get());
        } else {
            System.out.println("Tratamiento no encontrado por id");
        }


        return 0;
    }
}
