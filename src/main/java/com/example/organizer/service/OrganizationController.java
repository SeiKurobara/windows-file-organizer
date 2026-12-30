package com.example.organizer.service;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public interface OrganizationController {
    void organize(java.nio.file.Path root, Consumer<String> log);
}
