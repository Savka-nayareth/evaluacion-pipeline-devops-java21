package cl.duoc.evaluacionpipeline.controller;

import cl.duoc.evaluacionpipeline.exception.ProductoNoEncontradoException;
import cl.duoc.evaluacionpipeline.model.Producto;
import cl.duoc.evaluacionpipeline.service.ProductoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductoController.class)
class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductoService productoService;

    @Test
    void debeListarProductos() throws Exception {
        when(productoService.listar()).thenReturn(List.of(
                new Producto(1L, "Notebook", new BigDecimal("500000"), true)));

        mockMvc.perform(get("/api/productos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Notebook"));
    }

    @Test
    void debeBuscarProducto() throws Exception {
        when(productoService.buscarPorId(1L)).thenReturn(
                new Producto(1L, "Monitor", new BigDecimal("150000"), true));

        mockMvc.perform(get("/api/productos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void debeResponder404() throws Exception {
        when(productoService.buscarPorId(99L)).thenThrow(new ProductoNoEncontradoException(99L));

        mockMvc.perform(get("/api/productos/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void debeCrearProducto() throws Exception {
        when(productoService.crear(any())).thenReturn(
                new Producto(3L, "Mouse", new BigDecimal("19990"), true));

        mockMvc.perform(post("/api/productos")
                        .contentType("application/json")
                        .content("""
                                {"nombre":"Mouse","precio":19990,"activo":true}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3));
    }

    @Test
    void debeRechazarProductoInvalido() throws Exception {
        mockMvc.perform(post("/api/productos")
                        .contentType("application/json")
                        .content("""
                                {"nombre":"","precio":0,"activo":true}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detalles.nombre").exists())
                .andExpect(jsonPath("$.detalles.precio").exists());
    }

    @Test
    void debeInformarEstado() throws Exception {
        when(productoService.obtenerEstado()).thenReturn(Map.of("total", 2, "estado", "OPERATIVO"));

        mockMvc.perform(get("/api/productos/estado"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("OPERATIVO"));
    }
}
