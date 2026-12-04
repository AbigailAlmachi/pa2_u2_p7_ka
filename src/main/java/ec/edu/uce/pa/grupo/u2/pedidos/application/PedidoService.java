package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepoitory;

    public void guardar(Pedido pedido) {
        this.pedidoRepoitory.create(pedido);
    }

    public Optional<Pedido> buscarPorId(String id) {
        return this.pedidoRepoitory.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepoitory.readByNumber(numero);
    }

    public List<Pedido> buscarTodos() {
        return this.pedidoRepoitory.readAll();
    }

    @MedirTiempo
    public Optional<Pedido> buscarPorNumeroNativo(String numero) {
        return this.pedidoRepoitory.readByNumberNative(numero);
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepoitory.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductorNamed(String producto) {
        return this.pedidoRepoitory.readByProdutNamed(producto);
    }

    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepoitory.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductorNamedNative(String producto) {
        return this.pedidoRepoitory.readByProdutNamedNative(producto);
    }

    public Optional<Pedido> buscarPorNumeroCriteria(String numeroParametro) {
        return this.pedidoRepoitory.readByNumberCriteria(numeroParametro);
    }

    public List<Pedido> buscarTodosFiltros(String numero, String producto, Double precioMinimo) {
        return this.pedidoRepoitory.readAllFiltros(numero, producto, precioMinimo);
    }

    public List<Pedido> buscarTodosNativo() {
        return this.pedidoRepoitory.readAllNative();
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepoitory.update(pedido);
    }

    public void eliminar(String id) {
        this.pedidoRepoitory.delete(id);
    }
}
