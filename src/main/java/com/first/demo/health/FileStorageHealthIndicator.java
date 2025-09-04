package com.first.demo.health;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.autoconfigure.health.ConditionalOnEnabledHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
@Component("TMP Folder")
@ConditionalOnEnabledHealthIndicator("nas")
public class FileStorageHealthIndicator implements HealthIndicator {


    @Value(value = "${app.temp.path}")
    String path;

    @Override
    public Health health() {
        try {
            return checkDownstreamServiceHealth();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return new Health.Builder().down(e).build();
        }

    }

    private Health checkDownstreamServiceHealth() {
        try {

            Path fP = Paths.get(path);
            fP.toAbsolutePath();
        } catch (Exception e) {
            log.error("Healt Check no such file or directory", e);
            return new Health.Builder().down(e).withDetail("Error Path: {}", path).build();
        }
        return new Health.Builder().up().build();
    }

}



