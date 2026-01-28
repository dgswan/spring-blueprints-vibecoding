package org.blueprint.springblueprints.service.impl;

import lombok.SneakyThrows;
import org.blueprint.springblueprints.config.ApplicationConfiguration;
import org.blueprint.springblueprints.service.CdnService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = AzureCdnServiceImpl.class)
@EnableConfigurationProperties(ApplicationConfiguration.class)
class AzureCdnServiceImplTest {

    @Autowired
    private AzureCdnServiceImpl azureCdnService;

    @Test
    @SneakyThrows
    void upload_ShouldReturnCorrectUri_WhenFileExists() {
        Path tempFile = Files.createTempFile("test", ".txt");
        Files.write(tempFile, "test content".getBytes());
        File file = tempFile.toFile();

        URI result = azureCdnService.upload(file);

        assertEquals("https://spring-blueprints-bucket.azure.com/" + file.getName(), result.toString());
        
        Files.deleteIfExists(tempFile);
    }

    @Test
    void upload_ShouldThrowUncheckedIOException_WhenFileNotFound() {
        File nonExistentFile = new File("non-existent-file.txt");

        assertThrows(UncheckedIOException.class, () -> azureCdnService.upload(nonExistentFile));
    }
}