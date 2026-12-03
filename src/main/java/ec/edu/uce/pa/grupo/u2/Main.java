package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;

import ec.edu.uce.pa.grupo.u2.pedidos.application.AutorService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.LibroService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.MascotraService;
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
    private MascotraService mascotraService;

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

        System.out.println("-------------------------------------------------------------------------------------------");

        // CREATE
        Pedido pedido = new Pedido();
        pedido.setProducto("Producto de prueba 2");
        pedido.setPrecio(100.0);
        pedido.setFecha(LocalDateTime.now());

        pedidoService.guardar(pedido);

        Long id = pedido.getId();
        System.out.println("Pedido guardado con ID: " + id);

        // READ
        Pedido pedido1 = pedidoService.buscarPorId(id);
        System.out.println("Pedido encontrado: " + pedido1);

        // UPDATE
        pedido.setPrecio(200.0);
        pedidoService.actualizar(pedido);

        Pedido pedido2 = pedidoService.buscarPorId(id);
        System.out.println("Pedido actualizado: " + pedido2);

        // DELETE
        pedidoService.eliminar(id);
        System.out.println("Pedido eliminado");

        System.out.println("-------------------------------------------------------------------------------------------");

        Autor autor = new Autor();
        autor.setNombre("Abigail");
        autor.setNacionalidad("Ecuatoriana");
        autor.setFechaNacimiento("24-09-2044");

        autorService.guardar(autor);
        
        Long id1 = autor.getId();
        System.out.println("Autor guardado con ID: " + id1);

        Autor autor1 = autorService.buscarPorId(id1);
        System.out.println("Autor encontrado: " + autor1);

        // UPDATE
        autor.setNacionalidad("Colombiana");
        autorService.actualizar(autor);

        Autor autor2 = autorService.buscarPorId(id1);
        System.out.println("Autor actualizado: " + autor2);

        // DELETE
        autorService.eliminar(id1);
        System.out.println("Autor eliminado");


        System.out.println("-------------------------------------------------------------------------------------------");

        Libro libro = new Libro();
        libro.setTitulo("Mil y una noches");
        libro.setEditorial("Fargo");
        libro.setPrecio(45.0);

        libroService.guardar(libro);
        
        Long id2 = libro.getId();
        System.out.println("Libro guardado con ID: " + id2);

        Libro libro1 = libroService.buscarPorId(id2);
        System.out.println("Libro encontrado: " + libro1);

        // UPDATE
        libro.setAutor("Jeju");
        libroService.actualizar(libro);

        Libro libro2 = libroService.buscarPorId(id2);
        System.out.println("Libro actualizado: " + libro2);

        // DELETE
        libroService.eliminar(id2);
        System.out.println("Libro eliminado");

        System.out.println("-------------------------------------------------------------------------------------------");

        Mascota mascota = new Mascota();
        mascota.setNombre("Boddy");
        mascota.setColor("Dorado");
        mascota.setRaza("Golden");

        mascotraService.guardar(mascota);
        
        Long id3 = mascota.getId();
        System.out.println("Mascota guardado con ID: " + id3);

        Mascota mascota1 = mascotraService.buscarPorId(id3);
        System.out.println("Mascota encontrado: " + mascota1);

        // UPDATE
        mascota.setNombre("Scobby");
        mascotraService.actualizar(mascota);

        Mascota mascota2 = mascotraService.buscarPorId(id3);
        System.out.println("Mascota actualizado: " + mascota2);

        // DELETE
        mascotraService.eliminar(id3);
        System.out.println("Mascota eliminado");

        System.out.println("-------------------------------------------------------------------------------------------");

        Materia materia = new Materia();
        materia.setCarrera("Computación");
        materia.setCodigo("501-001");
        materia.setCredito("40");

        materiaService.guardar(materia);
        
        Long id4 = materia.getId();
        System.out.println("Materia guardado con ID: " + id4);

        Materia materia1 = materiaService.buscarPorId(id4);
        System.out.println("Materia encontrado: " + materia1);

        // UPDATE
        materia.setNombre("Análisis");
        materiaService.actualizar(materia);

        Materia materia2 = materiaService.buscarPorId(id4);
        System.out.println("Materia actualizado: " + materia2);

        // DELETE
        materiaService.eliminar(id4);
        System.out.println("Materia eliminado");

        System.out.println("-------------------------------------------------------------------------------------------");

        Tratamiento tratamiento = new Tratamiento();
        tratamiento.setNombre("Reparación de ligamentos");
        tratamiento.setDuracion("2 Horas");
        tratamiento.setValor(1599.99);

        tratamientoService.guardar(tratamiento);
        
        Long id5 = tratamiento.getId();
        System.out.println("Tratamiento guardado con ID: " + id5);

        Tratamiento tratamiento1 = tratamientoService.buscarPorId(id5);
        System.out.println("Tratamiento encontrado: " + tratamiento1);

        // UPDATE
        tratamiento.setNombre("Lesión de 3er Grado");
        tratamientoService.actualizar(tratamiento);

        Tratamiento tratamiento2 = tratamientoService.buscarPorId(id5);
        System.out.println("Tratamiento actualizado: " + tratamiento2);

        // DELETE
        tratamientoService.eliminar(id5);
        System.out.println("Tratamiento eliminado");

        System.out.println("-------------------------------------------------------------------------------------------");

        return 0;
    }
}