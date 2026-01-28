package org.blueprint.springblueprints;

import org.blueprint.springblueprints.service.FileService;
import org.blueprint.springblueprints.service.GDPRFileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.util.Collection;

@RestController
public class FileController {

    private final FileService fileService;
    private final GDPRFileService gdprFileService;
    private final Resource businessData;

    public FileController(FileService fileService,
                          GDPRFileService gdprFileService,
                          @Value("classpath:business-data.json") Resource businessData) {
        this.fileService = fileService;
        this.gdprFileService = gdprFileService;
        this.businessData = businessData;
    }

    @PostMapping("/upload")
    public Collection<URI> upload() {
        try {
            return fileService.upload(businessData.getFile());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @PostMapping("/gdpr-check")
    public void gdprCheck() {
        try {
            gdprFileService.check(businessData.getFile());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}