package org.blueprint.springblueprints.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.blueprint.springblueprints.annotations.ConditionalOnEnabledCdnProvider;
import org.blueprint.springblueprints.service.CdnService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;

@Service
@Slf4j
@ConditionalOnEnabledCdnProvider("cloud-front")
public class CloudFrontCdnServiceImpl implements CdnService {

    @Override
    public URI upload(File file) {
        try {
            log.info("Uploading file {} to CloudFront CDN", file.getName());
            return URI.create("https://spring-blueprints-bucket.aws.com/" + file.getName());
        } catch (Exception e) {
            throw new UncheckedIOException(new IOException(e));
        }
    }
}