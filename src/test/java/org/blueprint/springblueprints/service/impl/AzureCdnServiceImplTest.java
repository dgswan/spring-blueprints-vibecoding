package org.blueprint.springblueprints.service.impl;

import org.blueprint.springblueprints.config.ApplicationConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class AzureCdnServiceImplTest {

    @Mock
    private ApplicationConfiguration applicationConfiguration;

    private AzureCdnServiceImpl azureCdnService;

    @BeforeEach
    void setUp() {
        azureCdnService = new AzureCdnServiceImpl(applicationConfiguration);
    }

    @Test
    void upload_ShouldReturnCorrectUri_WhenFileExists() throws IOException {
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