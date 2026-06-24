package cl.duoc.evaluacionpipeline.controller;

import cl.duoc.evaluacionpipeline.dto.CrearProductoRequest;
import cl.duoc.evaluacionpipeline.model.Producto;
import cl.duoc.evaluacionpipeline.service.ProductoService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProductoController.class);
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listar() {
        LOGGER.info("Consulta de productos");
        return productoService.listar();
    }

    @GetMapping("/{id}")
    public Producto buscar(@PathVariable Long id) {
        LOGGER.info("Consulta de producto id={}", id);
        return productoService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody CrearProductoRequest request) {
        Producto creado = productoService.crear(request);
        LOGGER.info("Producto creado id={} nombre={}", creado.id(), creado.nombre());
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/estado")
    public Map<String, Object> estado() {
        return productoService.obtenerEstado();
    }
}
