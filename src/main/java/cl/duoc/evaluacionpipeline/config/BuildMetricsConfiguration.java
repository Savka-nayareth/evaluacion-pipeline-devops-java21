package cl.duoc.evaluacionpipeline.config;

import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(BuildProperties.class)
public class BuildMetricsConfiguration {

    public BuildMetricsConfiguration(MeterRegistry registry, BuildProperties properties) {
        Gauge.builder("build_coverage_percent", properties, BuildProperties::coveragePercent)
                .description("Porcentaje de cobertura de pruebas de la compilación desplegada")
                .register(registry);

        Gauge.builder("deployment_duration_seconds", properties,
                        BuildProperties::deploymentDurationSeconds)
                .description("Duración del despliegue automatizado en segundos")
                .register(registry);
    }
}
