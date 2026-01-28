package org.blueprint.springblueprints.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;

import jakarta.annotation.PostConstruct;
import java.util.Set;

@Slf4j
@ConfigurationProperties(prefix = "blueprint-config")
public record ApplicationConfiguration(
    Set<String> features,
    String primaryCdnProvider
) {
    
    @PostConstruct
    public void init() {
        log.info("ApplicationConfiguration: {}", this);
    }
}