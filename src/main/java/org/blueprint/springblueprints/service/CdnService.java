package org.blueprint.springblueprints.service;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;

public interface CdnService {
    URI upload(File file);
    
    default File download(String fileKey) {
        try {
            return Files.createTempFile("download", ".tmp").toFile();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}