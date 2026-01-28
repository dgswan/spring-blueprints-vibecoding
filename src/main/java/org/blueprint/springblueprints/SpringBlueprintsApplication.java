package org.blueprint.springblueprints;

import org.blueprint.springblueprints.config.ApplicationConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(ApplicationConfiguration.class)
public class SpringBlueprintsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBlueprintsApplication.class, args);
    }

}