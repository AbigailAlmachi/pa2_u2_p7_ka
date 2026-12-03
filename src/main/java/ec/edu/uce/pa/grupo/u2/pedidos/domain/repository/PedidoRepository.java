package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    public void create(Pedido pedido);

    public Optional<Pedido> read(String id);

    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();
    
    public Optional<Pedido> readByNumberNative(String numero);

    public Optional<Pedido> readByNumberNamed(String numero);

    public Optional<Pedido> readByProdutNamed(String producto);

    public Optional<Pedido> readByNumberNamedNative(String numero);

    public Optional<Pedido> readByNumberCriteria(String numeroParametro);

    public Optional<Pedido> readByProdutNamedNative(String producto);

    public List<Pedido> readAllNative();

    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);

    public void update(Pedido pedido);

    public void delete(String id);
}
