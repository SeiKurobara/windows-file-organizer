package com.example.organizer.domain;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface FileScanner {
    List<Path> scan(Path root) throws IOException;
}
