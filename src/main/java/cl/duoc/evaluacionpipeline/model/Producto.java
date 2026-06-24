package cl.duoc.evaluacionpipeline.model;

import java.math.BigDecimal;

public record Producto(
        Long id,
        String nombre,
        BigDecimal precio,
        boolean activo
) {
}
