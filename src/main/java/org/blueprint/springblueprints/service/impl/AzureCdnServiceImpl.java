package org.blueprint.springblueprints.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.blueprint.springblueprints.annotations.ConditionalOnEnabledCdnProvider;
import org.blueprint.springblueprints.annotations.GDPRCompliantCdn;
import org.blueprint.springblueprints.config.ApplicationConfiguration;
import org.blueprint.springblueprints.service.CdnService;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;

@Service
@Slf4j
//@GDPRCompliantCdn
@ConditionalOnEnabledCdnProvider("azure")
@RequiredArgsConstructor
public class AzureCdnServiceImpl implements CdnService {

    private final ApplicationConfiguration applicationConfiguration;

    @Override
    public URI upload(File file) {
        try {
            val bytes = FileCopyUtils.copyToByteArray(file);
            log.info("Uploaded {} bytes to Azure CDN", bytes.length);
            return URI.create("https://spring-blueprints-bucket.azure.com/" + file.getName());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}