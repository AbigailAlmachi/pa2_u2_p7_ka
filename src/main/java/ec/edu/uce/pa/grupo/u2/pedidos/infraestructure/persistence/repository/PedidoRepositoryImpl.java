package ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(String id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p WHERE p.numero = :numeroVariable",
                Pedido.class);

        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;

        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p",
                Pedido.class);

        return query.getResultList();
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(String id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumberNative(String numero) {

        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero",
                Pedido.class);

        query.setParameter("numero", numero);

        List<Pedido> resultados = query.getResultList();

        if (resultados.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(resultados.get(0));
    }

    @Override
    public List<Pedido> readAllNative() {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p",
                Pedido.class);

        return query.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProdutNamed(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative",
                Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProdutNamedNative(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative",
                Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByNumberCriteria(String numeroParametro) {

        // 1. Creamos la clase que va a construir la consulta
        CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();

        // 2.- Definimos que me va a responder la consulta
        CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);

        // 3. Definimos a la tabla que vamos a consultar
        Root<Pedido> entidad = miQuery.from(Pedido.class);

        // 4. Definimos la condicion de la consulta
        // cada condicion es un predicado, y se pueden concatenar con and() o or()
        // numer = 'numero
        Predicate condicion = miBuilder.equal(entidad.get("numero"), numeroParametro);

        // 5.- Definimos el SELECT de la consulta
        miQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    @Override
public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
    CriteriaBuilder miBuilder = this.entityManager.getCriteriaBuilder();
    CriteriaQuery<Pedido> miQuery = miBuilder.createQuery(Pedido.class);
    Root<Pedido> entidad = miQuery.from(Pedido.class);

    List<Predicate> condiciones = new ArrayList<>();

    if (numero != null && !numero.isEmpty()) {
        System.out.println("Filtro aplicado -> numero = " + numero);
        condiciones.add(miBuilder.equal(entidad.get("numero"), numero));
    }

    if (producto != null && !producto.isEmpty()) {
        System.out.println("Filtro aplicado -> producto LIKE %" + producto + "%");
        condiciones.add(miBuilder.like(entidad.get("producto"), "%" + producto + "%"));
    }

    if (precioMinimo != null) {
        System.out.println("Filtro aplicado -> precio >= " + precioMinimo);
        condiciones.add(miBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo));
    }

    miQuery.select(entidad).where(condiciones.toArray(new Predicate[0]));

    TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
    return query.getResultList();
}
}