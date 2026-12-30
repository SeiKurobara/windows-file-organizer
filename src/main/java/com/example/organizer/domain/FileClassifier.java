package com.example.organizer.domain;

import java.util.Map;
import java.nio.file.Path;

public interface FileClassifier {
    Map<String, String> classify(Path file);
}
