package org.blueprint.springblueprints.service.impl;

import lombok.RequiredArgsConstructor;
import org.blueprint.springblueprints.config.ApplicationConfiguration;
import org.blueprint.springblueprints.service.CdnService;
import org.blueprint.springblueprints.service.FileService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.net.URI;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final Collection<CdnService> cdnServices;
    private final ApplicationConfiguration applicationConfiguration;

    @Override
    public Collection<URI> upload(File file) {
        return cdnServices.stream()
                .map(service -> service.upload(file))
                .collect(Collectors.toUnmodifiableSet());
    }
}