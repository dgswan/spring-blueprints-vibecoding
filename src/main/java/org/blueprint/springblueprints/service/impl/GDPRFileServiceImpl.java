package org.blueprint.springblueprints.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.blueprint.springblueprints.annotations.GDPRCompliantCdn;
import org.blueprint.springblueprints.service.CdnService;
import org.blueprint.springblueprints.service.GDPRFileService;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
@Slf4j
public class GDPRFileServiceImpl implements GDPRFileService {

    private final CdnService cdnService;

    public GDPRFileServiceImpl(@GDPRCompliantCdn CdnService cdnService) {
        this.cdnService = cdnService;
    }

    @Override
    public void check(File file) {
        log.info("Checking file: {}", file.getAbsolutePath());
        val downloadedFile = cdnService.download(file.getName());
        log.info("Downloaded file for GDPR check: {}", downloadedFile.getAbsolutePath());
    }
}