package cl.duoc.evaluacionpipeline.controller;

import cl.duoc.evaluacionpipeline.config.BuildProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class InfoController {

    private final String applicationName;
    private final String version;
    private final BuildProperties buildProperties;

    public InfoController(
            @Value("${spring.application.name}") String applicationName,
            @Value("${info.app.version}") String version,
            BuildProperties buildProperties) {
        this.applicationName = applicationName;
        this.version = version;
        this.buildProperties = buildProperties;
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        return Map.of(
                "aplicacion", applicationName,
                "version", version,
                "java", System.getProperty("java.version"),
                "cobertura", buildProperties.coveragePercent(),
                "tiempoDespliegueSegundos", buildProperties.deploymentDurationSeconds(),
                "timestamp", Instant.now().toString()
        );
    }
}
