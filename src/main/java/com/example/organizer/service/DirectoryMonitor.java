package com.example.organizer.service;

import java.nio.file.Path;

public interface DirectoryMonitor {
    void startMonitoring(Path directory);
    void stopMonitoring();
}
