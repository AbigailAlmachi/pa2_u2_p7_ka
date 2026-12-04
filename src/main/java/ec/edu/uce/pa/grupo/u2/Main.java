package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Hello from Quarkus!");
        Pedido pedido = new Pedido();

        pedido.setProducto("Laptop HP");
        pedido.setPrecio(850.50);
        pedido.setFecha(LocalDateTime.now());
        pedido.setNumero("PED-001");

        pedidoService.guardar(pedido);

        Optional<Pedido> pedidoByNumberNativo = this.pedidoService.buscarPorNumeroNativo("PED-001");

        if (pedidoByNumberNativo.isPresent()) {
            System.out.println("Pedido encontrado por numero: " + pedidoByNumberNativo.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        return 0;
    }
}