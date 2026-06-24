package cl.duoc.evaluacionpipeline.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.build")
public record BuildProperties(
        double coveragePercent,
        double deploymentDurationSeconds
) {
}
