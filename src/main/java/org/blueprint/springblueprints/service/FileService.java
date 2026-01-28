package org.blueprint.springblueprints.service;

import java.io.File;
import java.net.URI;
import java.util.Collection;

public interface FileService {
    Collection<URI> upload(File file);
}