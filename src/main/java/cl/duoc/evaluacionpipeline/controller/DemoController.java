package cl.duoc.evaluacionpipeline.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DemoController.class);

    @GetMapping("/carga")
    public Map<String, Object> carga(@RequestParam(defaultValue = "10000") int iteraciones) {
        int limite = Math.max(1, Math.min(iteraciones, 1_000_000));
        long resultado = 0;
        for (int i = 0; i < limite; i++) {
            resultado += (long) i * i;
        }
        LOGGER.info("Carga controlada ejecutada con {} iteraciones", limite);
        return Map.of("iteraciones", limite, "resultado", resultado, "estado", "OK");
    }

    @GetMapping("/error")
    public void errorControlado() {
        LOGGER.error("Error controlado generado para evidenciar observabilidad");
        throw new IllegalStateException("Falla controlada para demostrar métricas y logs");
    }
}
