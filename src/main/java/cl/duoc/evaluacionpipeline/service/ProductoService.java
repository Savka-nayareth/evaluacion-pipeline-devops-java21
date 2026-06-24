package cl.duoc.evaluacionpipeline.service;

import cl.duoc.evaluacionpipeline.dto.CrearProductoRequest;
import cl.duoc.evaluacionpipeline.exception.ProductoNoEncontradoException;
import cl.duoc.evaluacionpipeline.model.Producto;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductoService {

    private final Map<Long, Producto> productos = new ConcurrentHashMap<>();
    private final AtomicLong secuencia = new AtomicLong(0);
    private final Counter productosCreados;

    public ProductoService(MeterRegistry meterRegistry) {
        this.productosCreados = Counter.builder("productos_creados_total")
                .description("Cantidad total de productos creados")
                .register(meterRegistry);

        Gauge.builder("productos_activos", productos, mapa -> mapa.values().stream()
                        .filter(Producto::activo)
                        .count())
                .description("Cantidad actual de productos activos")
                .register(meterRegistry);

        guardarInicial("Notebook DevOps", new BigDecimal("699990"), true);
        guardarInicial("Monitor Cloud", new BigDecimal("189990"), true);
    }

    public List<Producto> listar() {
        return productos.values().stream()
                .sorted(Comparator.comparing(Producto::id))
                .toList();
    }

    public Producto buscarPorId(Long id) {
        Producto producto = productos.get(id);
        if (producto == null) {
            throw new ProductoNoEncontradoException(id);
        }
        return producto;
    }

    public Producto crear(CrearProductoRequest request) {
        long id = secuencia.incrementAndGet();
        Producto producto = new Producto(id, request.nombre().trim(), request.precio(), request.activo());
        productos.put(id, producto);
        productosCreados.increment();
        return producto;
    }

    public Map<String, Object> obtenerEstado() {
        long activos = productos.values().stream().filter(Producto::activo).count();
        return Map.of(
                "total", productos.size(),
                "activos", activos,
                "inactivos", productos.size() - activos,
                "estado", "OPERATIVO"
        );
    }

    private void guardarInicial(String nombre, BigDecimal precio, boolean activo) {
        long id = secuencia.incrementAndGet();
        productos.put(id, new Producto(id, nombre, precio, activo));
    }
}
