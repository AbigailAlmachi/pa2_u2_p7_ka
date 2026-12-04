
package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepoitory;

    public void guardar(Pedido pedido) {
        pedidoRepoitory.create(pedido);
    }

    public Optional<Pedido> buscarPorId(String id) {
        return pedidoRepoitory.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return pedidoRepoitory.readByNumber(numero);
    }

    public List<Pedido> buscarTodos() {
        return pedidoRepoitory.readAll();
    }

    public Optional<Pedido> buscarPorNumeroNativo(String numero) {
        return pedidoRepoitory.readByNumberNative(numero);
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return pedidoRepoitory.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductorNamed(String producto) {
        return pedidoRepoitory.readByProductNamed(producto);
    }

    public List<Pedido> buscarTodosNativo() {
        return pedidoRepoitory.readAllNative();
    }

    public void actualizar(Pedido pedido) {
        pedidoRepoitory.update(pedido);
    }

    public void eliminar(String id) {
        pedidoRepoitory.delete(id);
    }
}
