package cl.duoc.evaluacionpipeline.service;

import cl.duoc.evaluacionpipeline.dto.CrearProductoRequest;
import cl.duoc.evaluacionpipeline.exception.ProductoNoEncontradoException;
import cl.duoc.evaluacionpipeline.model.Producto;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductoServiceTest {

    private SimpleMeterRegistry meterRegistry;
    private ProductoService service;

    @BeforeEach
    void setUp() {
        meterRegistry = new SimpleMeterRegistry();
        service = new ProductoService(meterRegistry);
    }

    @Test
    void debeListarProductosIniciales() {
        assertThat(service.listar()).hasSize(2);
    }

    @Test
    void debeBuscarProductoExistente() {
        Producto producto = service.buscarPorId(1L);
        assertThat(producto.nombre()).isEqualTo("Notebook DevOps");
    }

    @Test
    void debeLanzarExcepcionCuandoNoExiste() {
        assertThatThrownBy(() -> service.buscarPorId(999L))
                .isInstanceOf(ProductoNoEncontradoException.class)
                .hasMessageContaining("999");
    }

    @Test
    void debeCrearProductoYActualizarMetrica() {
        Producto creado = service.crear(new CrearProductoRequest(
                "  Teclado CI/CD  ", new BigDecimal("39990"), true));

        assertThat(creado.id()).isEqualTo(3L);
        assertThat(creado.nombre()).isEqualTo("Teclado CI/CD");
        assertThat(service.listar()).hasSize(3);
        assertThat(meterRegistry.get("productos_creados_total").counter().count()).isEqualTo(1.0);
    }

    @Test
    void debeEntregarEstadoFuncional() {
        assertThat(service.obtenerEstado())
                .containsEntry("total", 2)
                .containsEntry("activos", 2L)
                .containsEntry("estado", "OPERATIVO");
    }
}
